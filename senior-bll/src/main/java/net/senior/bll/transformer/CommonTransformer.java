package net.senior.bll.transformer;

public interface CommonTransformer<E, B> {

    public B transformFromEntityToBean(E entity, String lang);

    public E transformFromBeanToEntity(B bean);
}