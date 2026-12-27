package net.senior.spring.bl.transformer;

public interface CommonTransformer<E, B> {

    public B transformFromEntityToBean(E entity, String lang);

    public E transformFromBeanToEntity(B bean);
}