package com.dtie.gob.consulta.controller;

import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;

import com.inei.gob.model.DepartmentBean;
import com.inei.gob.model.DirectorioBean;
import com.inei.gob.model.DistrictBean;
import com.inei.gob.model.ProvinceBean;

public class DirectorioModeloItemRenderer implements ListitemRenderer{

	@Override
	public void render(Listitem item, Object data, int index) throws Exception {
		
       DirectorioBean   directorioBean =  (DirectorioBean)data;
       
		 Listcell    lc=  null;
		 
		 lc =  new   Listcell("1");
		 lc.setParent(item);   
		 
		 
		 lc =  new   Listcell(directorioBean.getDir_organizacion());
		 lc.setParent(item);   
		
		 
		 lc =  new   Listcell(directorioBean.getRuc());
		 lc.setParent(item);   
		 
		 
		 lc =  new   Listcell(directorioBean.getDistrictBean().getProvinceBean().getDepartmentBean().getDpto_nombr());
		 lc.setParent(item);
		 
		 
		 lc =  new   Listcell(directorioBean.getDistrictBean().getProvinceBean().getProv_nombre());
		 lc.setParent(item);   
		 
		 
		 lc =  new   Listcell(directorioBean.getDistrictBean().getDist_nombre());
		 lc.setParent(item);   
		 
		 
       
       /*
	
			directorioBean = new DirectorioBean();
				
				directorioBean.setDir_organizacion(rs.getString(1));
				directorioBean.setRuc(rs.getString(2));
				
				departmentBean =  new DepartmentBean();
				provinceBean =  new ProvinceBean();
				distritoBean = new DistrictBean();
				
				
				departmentBean = new DepartmentBean();
				departmentBean.setDpto_nombr(rs.getString(3));
				distritoBean.getProvinceBean().setDepartmentBean(departmentBean);
				
 				provinceBean =  new ProvinceBean();
 				provinceBean.setProv_nombre(rs.getString(4));
 				distritoBean.setProvinceBean(provinceBean);
				
 				
				distritoBean.setDist_nombre(rs.getString(5));
				directorioBean.setDistrictBean(distritoBean);

				directoryAll.add(directorioBean);
				
		
		
		*/
	}

}
