import React, { useEffect, useState } from 'react';
const API = import.meta.env.VITE_API_URL.replace(/\/$/, '');
const BRANDS = API.replace(/\/car$/, '/brand');
const types = ['Sedán','SUV','Hatchback','Pickup','Coupé'];
const empty = {id:null,brandId:'',modelId:'',versionId:'',year:'',type:'Sedán'};
async function request(url, method='GET', payload) {
  const response = await fetch(url, {method, headers: payload ? {'Content-Type':'application/json','Accept':'application/json'} : {'Accept':'application/json'}, ...(payload ? {body:JSON.stringify(payload)} : {})});
  if (!response.ok) throw new Error(`Error HTTP ${response.status}: ${await response.text()}`);
  return response.status === 204 ? null : response.json();
}
export default function App() {
  const [cars,setCars]=useState([]), [brands,setBrands]=useState([]), [form,setForm]=useState(empty);
  const [error,setError]=useState(''), [message,setMessage]=useState(''), [busy,setBusy]=useState(false);
  const models=brands.find(b=>String(b.id)===form.brandId)?.models || [];
  const versions=models.find(m=>String(m.id)===form.modelId)?.versions || [];
  const reload=async()=>setCars(await request(API));
  async function load(){setError('');setBusy(true);try{const [c,b]=await Promise.all([request(API),request(BRANDS)]);setCars(c);setBrands(b);}catch(e){setError(e.message);}finally{setBusy(false);}}
  useEffect(()=>{load();},[]);
  function change(e){const {name,value}=e.target;setForm(f=>({...f,[name]:value,...(name==='brandId'?{modelId:'',versionId:''}:name==='modelId'?{versionId:''}:{})}));}
  async function save(e){e.preventDefault();setBusy(true);setError('');setMessage('');try{const payload={versionId:Number(form.versionId),year:Number(form.year),type:form.type,...(form.id!==null?{id:form.id}:{})};await request(API,form.id===null?'POST':'PUT',payload);setForm(empty);setMessage('Vehículo guardado.');await reload();}catch(e){setError(e.message);}finally{setBusy(false);}}
  async function edit(id){setBusy(true);setError('');setMessage('');try{const car=await request(`${API}/${id}`);for(const b of brands){for(const m of b.models||[]){if((m.versions||[]).some(v=>v.id===car.versionId)){setForm({id:car.id,brandId:String(b.id),modelId:String(m.id),versionId:String(car.versionId),year:String(car.year),type:car.type});return;}}}throw new Error('No se encontró la versión en el catálogo.');}catch(e){setError(e.message);}finally{setBusy(false);}}
  async function remove(id){if(!window.confirm('¿Eliminar este vehículo?'))return;setBusy(true);setError('');setMessage('');try{await request(`${API}/${id}`,'DELETE');if(form.id===id)setForm(empty);setMessage('Vehículo eliminado.');await reload();}catch(e){setError(e.message);}finally{setBusy(false);}}
  return <main><header><p>CONCESIONARIA / ADMINISTRACIÓN</p><h1>Inventario de vehículos</h1><span>
    <span>linea  span</span>
    {cars.length} vehículos registrados</span></header>
  {error&&<p role="alert" className="error">{error}</p>}{message&&<p role="status" className="success">{message}</p>}
  <section><h2>{form.id===null?'Registrar vehículo':'Editar vehículo'}</h2><form onSubmit={save}><label>Marca<select required name="brandId" value={form.brandId} onChange={change}><option value="">Seleccionar</option>{brands.map(b=><option key={b.id} value={b.id}>{b.name}</option>)}</select></label><label>Modelo<select required name="modelId" value={form.modelId} onChange={change} disabled={!form.brandId}><option value="">Seleccionar</option>{models.map(m=><option key={m.id} value={m.id}>{m.name}</option>)}</select></label><label>Versión<select required name="versionId" value={form.versionId} onChange={change} disabled={!form.modelId}><option value="">Seleccionar</option>{versions.map(v=><option key={v.id} value={v.id}>{v.name}</option>)}</select></label><label>Año<input required type="number" min="1886" max="2100" name="year" value={form.year} onChange={change}/></label><label>Tipo<select name="type" value={form.type} onChange={change}>{types.map(t=><option key={t}>{t}</option>)}</select></label><div className="actions"><button disabled={busy||!form.versionId}>{form.id===null?'Registrar':'Guardar cambios'}</button>{form.id!==null&&<button type="button" className="secondary" onClick={()=>setForm(empty)}>Cancelar</button>}</div></form></section>
  <section><div className="heading"><h2>Vehículos</h2><button className="secondary" disabled={busy} onClick={load}>Actualizar</button></div><div className="table"><table><thead><tr>{['Inventario','Marca','Modelo','Versión','Año','Tipo','Acciones'].map(t=><th key={t}>{t}</th>)}</tr></thead><tbody>{cars.map(c=><tr key={c.id}><td>{c.inventoryNumber}</td><td>{c.brand}</td><td>{c.model}</td><td>{c.version}</td><td>{c.year}</td><td>{c.type}</td><td><button disabled={busy} className="secondary" onClick={()=>edit(c.id)}>Editar</button> <button disabled={busy} className="danger" onClick={()=>remove(c.id)}>Eliminar</button></td></tr>)}{!cars.length&&<tr><td colSpan="7">{busy?'Cargando…':'No hay vehículos registrados.'}</td></tr>}</tbody></table></div></section></main>;
}
