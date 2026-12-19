package moe.paring.createlogisticsbackport.ponder;
import java.util.UUID;

import com.simibubi.create.foundation.ponder.ElementLink;
import com.simibubi.create.foundation.ponder.element.PonderElement;

public class ElementLinkImpl<T extends PonderElement> extends ElementLink<T> {

    private final Class<T> elementClass;
    private final UUID id;

    public ElementLinkImpl(Class<T> elementClass) {
        this(elementClass, UUID.randomUUID());
    }

    public ElementLinkImpl(Class<T> elementClass, UUID id) {
        super(elementClass,id);
        this.elementClass = elementClass;
        this.id = id;
    }

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public T cast(PonderElement e) {
        return elementClass.cast(e);
    }
}