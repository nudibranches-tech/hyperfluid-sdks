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

/**
 * One install-time custom domain and the public app that serves it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AppInstanceCustomDomain {
    @JsonProperty("component")
    private String component;

    @JsonProperty("fqdn")
    private String fqdn;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AppInstanceCustomDomain() {}

    private AppInstanceCustomDomain(Builder builder) {
        this.component = builder.component;
        this.fqdn = builder.fqdn;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AppInstanceCustomDomain}.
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
        builder.component = component;
        builder.fqdn = fqdn;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Template component name of a public ContainerApp (one declaring <code>network.host</code>).
     *
     * @return the value, never null
     */
    public String component() {
        return Utils.required(component, "component");
    }

    /**
     * FQDN the org has verified, e.g. <code>git.acme.com</code>.
     *
     * @return the value, never null
     */
    public String fqdn() {
        return Utils.required(fqdn, "fqdn");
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
        AppInstanceCustomDomain that = (AppInstanceCustomDomain) o;
        return Objects.equals(component, that.component)
                && Objects.equals(fqdn, that.fqdn)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(component, fqdn, additionalProperties);
    }

    @Override
    public String toString() {
        return "AppInstanceCustomDomain{"
                + "component="
                + component
                + ", fqdn="
                + fqdn
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AppInstanceCustomDomain}. */
    public static final class Builder {
        private String component;
        private String fqdn;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Template component name of a public ContainerApp (one declaring <code>network.host</code>
         * ).
         *
         * @param component the value
         * @return this builder
         */
        public Builder component(String component) {
            this.component = component;
            return this;
        }

        /**
         * FQDN the org has verified, e.g. <code>git.acme.com</code>.
         *
         * @param fqdn the value
         * @return this builder
         */
        public Builder fqdn(String fqdn) {
            this.fqdn = fqdn;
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
         * The {@code AppInstanceCustomDomain}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AppInstanceCustomDomain build() {
            Utils.checkRequired(component, "component");
            Utils.checkRequired(fqdn, "fqdn");
            return new AppInstanceCustomDomain(this);
        }
    }

    /**
     * Parse {@code json} as {@code AppInstanceCustomDomain}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AppInstanceCustomDomain fromJson(String json) {
        return Utils.parse(json, AppInstanceCustomDomain.class);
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
