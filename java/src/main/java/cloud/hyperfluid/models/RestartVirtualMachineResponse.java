// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RestartVirtualMachineResponse {
    @JsonProperty("restart_request")
    private String restartRequest;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RestartVirtualMachineResponse() {}

    private RestartVirtualMachineResponse(Builder builder) {
        this.restartRequest = builder.restartRequest;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RestartVirtualMachineResponse}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.restartRequest = restartRequest;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The token written to <code>spec.restartRequest</code>. The restart is handled once the
     * operator stamps it on the virtual machine it runs.
     *
     * @return the value, never null
     */
    public String restartRequest() {
        return Utils.required(restartRequest, "restart_request");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RestartVirtualMachineResponse that = (RestartVirtualMachineResponse) o;
        return Objects.equals(restartRequest, that.restartRequest)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(restartRequest, additionalProperties);
    }

    @Override
    public String toString() {
        return "RestartVirtualMachineResponse{"
                + "restartRequest="
                + restartRequest
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RestartVirtualMachineResponse}. */
    public static final class Builder {
        private String restartRequest;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The token written to <code>spec.restartRequest</code>. The restart is handled once the
         * operator stamps it on the virtual machine it runs.
         *
         * @param restartRequest the value
         * @return this builder
         */
        public Builder restartRequest(String restartRequest) {
            this.restartRequest = restartRequest;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code RestartVirtualMachineResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RestartVirtualMachineResponse build() {
            Utils.checkRequired(restartRequest, "restart_request");
            return new RestartVirtualMachineResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RestartVirtualMachineResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RestartVirtualMachineResponse fromJson(String json) {
        return Utils.parse(json, RestartVirtualMachineResponse.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
