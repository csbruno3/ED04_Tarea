/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package cuentas;

/**
* La clase CCuenta guarda el nombre, la cuenta, el saldo y tipo de interes de la cuenta de una persona
 * @author Bruno
 * @version 1.1
 * @since 1.0
*/

public class CCuenta {


    private String nombre;
    private String cuenta;
    private double saldo;
    private double tipoInteres;


    /**
     * Constructor vacio de la clase CCuenta.
  

     */
    public CCuenta()
    {
    }

    /**
     * Constructor con parametros de la clase CCuenta.
     * 
     * @param nom: nombre de la persona propietaria de la cuenta
     * @param cue: numero de cuenta
     * @param sal: saldo de la cuenta
     * @param tipo: tipo de interes sobre la cuenta
     */
    
    public CCuenta(String nom, String cue, double sal, double tipo)
    {
        nombre =nom;
        cuenta=cue;
        saldo=sal;
        
        //asignamos el tipo al atributo tipoInteres
        tipoInteres = tipo;
    }
    
    /**
     * Metodo que asigna un nombre a la cuenta
     * @param nom: nombre de la persona propietaria de la cuenta
     */
    

    public void asignarNombre(String nom)
    {
        setNombre(nom);
    }

    /**
     * Obtiene el nombre de la persona propietaria de la cuenta.
     * 
     * @return  nombre de la persona propietaria de la cuenta.
     */
    
    public String obtenerNombre()
    {
        return getNombre();
    }


    /**
     * Devuelve el saldo de la cuenta.
     * 
     * @return saldo actual de la cuenta
     */
    
    public double estado()
    {
        return saldo;
    }


    /**
     * Metodo que le anhade una cantidad a la cuenta
     * 
     * @param cantidad anhadida a la cuenta que debe ser mayor que 0
     * @throws Exception si la cantidad es menor a 0
     */
    
    
    public void ingresar(double cantidad) throws Exception
    {
        if (cantidad<0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        saldo = saldo + cantidad;
    }

    
    /**
     * Metodo que resta una cantidad a la cuenta
     * 
     * @param cantidad que se resta a la cuenta que debe ser mayor que 0
     * @throws Exception si la cantidad es menor  o igual a 0
     * @throws Exception si la cantidad mayor que el estado
     */
    
    public void retirar(double cantidad) throws Exception
    {
        if (cantidad <= 0)
            throw new Exception ("No se puede retirar una cantidad negativa");
        if (estado()< cantidad)
            throw new Exception ("No se hay suficiente saldo");
        saldo = saldo - cantidad;
    }

    
    /**
     * Devuelve el valor del atributo cuenta.
     * 
     * @return el número de cuenta como cadena de texto
     */

    public String obtenerCuenta()
    {
        return cuenta;
    }


    /**
     * Devuelve el nombre del propietario de la cuenta.
     * 
     * @return el nombre del propietario 
     */
    
    public String getNombre() {
        return nombre;
    }


    /**
     * Modifica el nombre del propietario.
     * 
     * @param nombre: nuevo nombre a modificar
     * 
     */
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    /**
     * Devuelve el tipo de interes asociado a la cuenta.
     * 
     * @return el tipo de interes  
     */
    
    public double getTipoInteres() {
        return tipoInteres;
    }


    /**
     * modifica el tipo de interés para la cuenta.
     * 
     * @param tipoInteres: nuevo tipo de interes a modificar 
     */
    
    public void setTipoInteres(double tipoInteres) {
        this.tipoInteres = tipoInteres;
    }

    /**
     * Devuelve el número de cuenta.
     * 
     * @return el número de cuenta como cadena de texto
     */
    
	public String getCuenta() {
		return cuenta;
	}

	/**
	 * Modifica el número de cuenta.
	 * 
	 * @param cuenta: nuevo número de cuenta a modificar 
	 */
	
	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	/**
	 * Devuelve el saldo actual de la cuenta.
	 * 
	 * @return el saldo como valor numérico
	 */
	
	public double getSaldo() {
		return saldo;
	}

	/**
	 * Modifica el saldo de la cuenta.
	 * 
	 * @param saldo: nuevo saldo a modificar 
	 */
	
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
    
    
    
    
}
