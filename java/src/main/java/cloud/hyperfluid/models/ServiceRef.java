// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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
import java.util.Optional;

/**
 * One endpoint of a link: a service of a known kind, referenced by name within the harbor namespace
 * the link lives in (both endpoints live there).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ServiceRef {
    @JsonProperty("kind")
    private ServiceLinkKind kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("uid")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> uid = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ServiceRef() {}

    private ServiceRef(Builder builder) {
        this.kind = builder.kind;
        this.name = builder.name;
        this.uid = builder.uid;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ServiceRef}.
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
        builder.kind = kind;
        builder.name = name;
        builder.uid = uid;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public ServiceLinkKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Immutable UID of the endpoint object this link was authorised for. The console stamps it for
     * an <code>HfVirtualMachine</code> or <code>DevWorkstation</code> endpoint, so a later object
     * that reuses the name never inherits the link (<code>EndpointReplaced</code>). Absent on a
     * link created by hand: the operator then pins the UID it first resolves in <code>
     * status.resolved*Uid</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> uid() {
        return uid.asOptional();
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
        ServiceRef that = (ServiceRef) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(uid, that.uid)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, name, uid, additionalProperties);
    }

    @Override
    public String toString() {
        return "ServiceRef{"
                + "kind="
                + kind
                + ", name="
                + name
                + ", uid="
                + uid
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ServiceRef}. */
    public static final class Builder {
        private ServiceLinkKind kind;
        private String name;
        private JsonField<String> uid = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(ServiceLinkKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Immutable UID of the endpoint object this link was authorised for. The console stamps it
         * for an <code>HfVirtualMachine</code> or <code>DevWorkstation</code> endpoint, so a later
         * object that reuses the name never inherits the link (<code>EndpointReplaced</code>).
         * Absent on a link created by hand: the operator then pins the UID it first resolves in
         * <code>status.resolved*Uid</code>.
         *
         * @param uid the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder uid(String uid) {
            this.uid = JsonField.ofNullable(uid);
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
         * The {@code ServiceRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ServiceRef build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            return new ServiceRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code ServiceRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ServiceRef fromJson(String json) {
        return Utils.parse(json, ServiceRef.class);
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
