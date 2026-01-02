package com.inei.gob.newRow.Controller;
import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;
import com.inei.gob.model.MgradoBean;
public class degreeItemRenderer implements ListitemRenderer {

	@Override
	public void render(Listitem item, Object data, int arg2) throws Exception {

		MgradoBean  mDegreeBean =  (MgradoBean) data;
		
		Listcell  cell =  null;

		cell =  new   Listcell(mDegreeBean.getGra_nombre());
		cell.setParent(item);
		
		cell =  new   Listcell(mDegreeBean.getGra_codigo());
		cell.setParent(item);
		
		item.setAttribute("data", data);
	}

}
