package com.web.pojo;

import java.io.Serializable;

public class GradeDto implements Serializable {
	private static final long serialVersionUID = 3323753660096965908L;
	private String xn; // 学年
	private int xq; // 学期
	private String xy; // 学院
	private String zymc; // 专业名称
	private String xzb; // 学籍班
	private String xh; // 学号
	private String xm; // 姓名
	private String kcmc; // 课程名称
	private String kcxz; // 课程性质
	private String xf; // 学分
	private String cj; // 成绩
	private String pscj; // 平时成绩
	private String qmcj; // 期末成绩

	public GradeDto() {
		super();
	}
	
	
	public GradeDto(String xh, String xm, String qmcj) {
		super();
		this.xh = xh;
		this.xm = xm;
		this.qmcj = qmcj;
	}

	public GradeDto(String xn, int xq, String xy, String zymc, String xzb, String xh, String xm, String kcmc,
			String kcxz, String xf, String cj, String pscj, String qmcj) {
		super();
		this.xn = xn;
		this.xq = xq;
		this.xy = xy;
		this.zymc = zymc;
		this.xzb = xzb;
		this.xh = xh;
		this.xm = xm;
		this.kcmc = kcmc;
		this.kcxz = kcxz;
		this.xf = xf;
		this.cj = cj;
		this.pscj = pscj;
		this.qmcj = qmcj;
	}

	public String getXn() {
		return xn;
	}

	public void setXn(String xn) {
		this.xn = xn;
	}

	public int getXq() {
		return xq;
	}

	public void setXq(int xq) {
		this.xq = xq;
	}

	public String getXy() {
		return xy;
	}

	public void setXy(String xy) {
		this.xy = xy;
	}

	public String getZymc() {
		return zymc;
	}

	public void setZymc(String zymc) {
		this.zymc = zymc;
	}

	public String getXzb() {
		return xzb;
	}

	public void setXzb(String xzb) {
		this.xzb = xzb;
	}

	public String getXh() {
		return xh;
	}

	public void setXh(String xh) {
		this.xh = xh;
	}

	public String getXm() {
		return xm;
	}

	public void setXm(String xm) {
		this.xm = xm;
	}

	public String getKcmc() {
		return kcmc;
	}

	public void setKcmc(String kcmc) {
		this.kcmc = kcmc;
	}

	public String getKcxz() {
		return kcxz;
	}

	public void setKcxz(String kcxz) {
		this.kcxz = kcxz;
	}

	public String getXf() {
		return xf;
	}

	public void setXf(String xf) {
		this.xf = xf;
	}

	public String getCj() {
		return cj;
	}

	public void setCj(String cj) {
		this.cj = cj;
	}

	public String getPscj() {
		return pscj;
	}

	public void setPscj(String pscj) {
		this.pscj = pscj;
	}

	public String getQmcj() {
		return qmcj;
	}

	public void setQmcj(String qmcj) {
		this.qmcj = qmcj;
	}

	@Override
	public String toString() {
		return "GradeEntity [xn=" + xn + ", xq=" + xq + ", xy=" + xy + ", zymc=" + zymc + ", xzb=" + xzb + ", xh=" + xh
				+ ", xm=" + xm + ", kcmc=" + kcmc + ", kcxz=" + kcxz + ", xf=" + xf + ", cj=" + cj + ", pscj=" + pscj
				+ ", qmcj=" + qmcj + "]";
	}
}
