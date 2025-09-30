package de.tollcollect.pactproducerspringboot.service;

import org.springframework.stereotype.Service;

@Service
public class StateService {
    
    private final ThreadLocal<Boolean> notFoundState = ThreadLocal.withInitial(() -> false);
    
    public void setNotFoundState(boolean notFound) {
        notFoundState.set(notFound);
    }
    
    public boolean isNotFoundState() {
        return notFoundState.get();
    }
    
    public void clearState() {
        notFoundState.remove();
    }
}
