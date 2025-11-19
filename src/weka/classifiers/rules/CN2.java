/**
 * 
 */
package weka.classifiers.rules;

import weka.classifiers.AbstractClassifier;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

/**
 * @author alumno
 * Se debe comentar el código
 */
public class CN2 extends AbstractClassifier {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1789045553777829235L;

	/* (non-Javadoc)
	 * @see weka.classifiers.Classifier#buildClassifier(weka.core.Instances)
	 */
	/**
	 * @param datos
	 */
	@Override
	public void buildClassifier(Instances datos) throws Exception {
		// TODO Crea una lista de reglas

	}

	/**
	 * @param ejemplo
	 */
	@Override
	public double classifyInstance(Instance ejemplo) throws Exception {
		// TODO Dada una lista de reglas clasifica un ejemplo
		return 0;
	}
	
	/**
	 * 
	 */
	@Override
	public String toString() {
		// TODO Escribe las reglas encontradas
		return ("Las reglas son:");
	}
	
	/**
	 * @param args
	 * @throws Exception 
	 */
	public static void main(String[] args) throws Exception {
		// Para pruebas
		CN2 cn2 = new CN2();

		// Lee datos de tenis
		DataSource source = new DataSource("weather.nominal.arff");
		Instances datos = source.getDataSet();

		// Imprimelos 
		System.out.println(datos);

		cn2.buildClassifier(datos);

		// Clasifica el primero
		System.out.println(cn2.classifyInstance(datos.firstInstance()));

		
		
		
	}

}
