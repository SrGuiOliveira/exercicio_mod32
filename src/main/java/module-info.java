/**
 * 
 */
/**
 * 
 */
module produto_jpa {
	requires junit;
	requires java.persistence;
	
	opens gui.domain to org.hibernate.orm.core;
}