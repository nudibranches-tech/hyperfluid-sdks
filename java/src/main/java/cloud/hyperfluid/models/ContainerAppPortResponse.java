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
 * One port the container listens on, as returned to the UI.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerAppPortResponse {
    @JsonProperty("app_protocol")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AppProtocol> appProtocol = JsonField.missing();

    @JsonProperty("container_port")
    private Integer containerPort;

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("primary")
    private Boolean primary;

    @JsonProperty("protocol")
    private PortProtocol protocol;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppPortResponse() {}

    private ContainerAppPortResponse(Builder builder) {
        this.appProtocol = builder.appProtocol;
        this.containerPort = builder.containerPort;
        this.name = builder.name;
        this.primary = builder.primary;
        this.protocol = builder.protocol;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppPortResponse}.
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
        builder.appProtocol = appProtocol;
        builder.containerPort = containerPort;
        builder.name = name;
        builder.primary = primary;
        builder.protocol = protocol;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code app_protocol} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AppProtocol> appProtocol() {
        return appProtocol.asOptional();
    }

    /**
     * The {@code container_port} property.
     *
     * @return the value, never null
     */
    public Integer containerPort() {
        return Utils.required(containerPort, "container_port");
    }

    /**
     * <code>null</code> for an app still on the deprecated single-<code>port</code> form, which
     * carries no name to report.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * Whether public routes and the default health probe target this port.
     *
     * @return the value, never null
     */
    public Boolean primary() {
        return Utils.required(primary, "primary");
    }

    /**
     * The {@code protocol} property.
     *
     * @return the value, never null
     */
    public PortProtocol protocol() {
        return Utils.required(protocol, "protocol");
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
        ContainerAppPortResponse that = (ContainerAppPortResponse) o;
        return Objects.equals(appProtocol, that.appProtocol)
                && Objects.equals(containerPort, that.containerPort)
                && Objects.equals(name, that.name)
                && Objects.equals(primary, that.primary)
                && Objects.equals(protocol, that.protocol)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appProtocol, containerPort, name, primary, protocol, additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppPortResponse{"
                + "appProtocol="
                + appProtocol
                + ", containerPort="
                + containerPort
                + ", name="
                + name
                + ", primary="
                + primary
                + ", protocol="
                + protocol
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppPortResponse}. */
    public static final class Builder {
        private JsonField<AppProtocol> appProtocol = JsonField.missing();
        private Integer containerPort;
        private JsonField<String> name = JsonField.missing();
        private Boolean primary;
        private PortProtocol protocol;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code app_protocol} property.
         *
         * @param appProtocol the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder appProtocol(AppProtocol appProtocol) {
            this.appProtocol = JsonField.ofNullable(appProtocol);
            return this;
        }

        /**
         * The {@code container_port} property.
         *
         * @param containerPort the value
         * @return this builder
         */
        public Builder containerPort(Integer containerPort) {
            this.containerPort = containerPort;
            return this;
        }

        /**
         * <code>null</code> for an app still on the deprecated single-<code>port</code> form, which
         * carries no name to report.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * Whether public routes and the default health probe target this port.
         *
         * @param primary the value
         * @return this builder
         */
        public Builder primary(Boolean primary) {
            this.primary = primary;
            return this;
        }

        /**
         * The {@code protocol} property.
         *
         * @param protocol the value
         * @return this builder
         */
        public Builder protocol(PortProtocol protocol) {
            this.protocol = protocol;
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
         * The {@code ContainerAppPortResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppPortResponse build() {
            Utils.checkRequired(containerPort, "container_port");
            Utils.checkRequired(primary, "primary");
            Utils.checkRequired(protocol, "protocol");
            return new ContainerAppPortResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppPortResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppPortResponse fromJson(String json) {
        return Utils.parse(json, ContainerAppPortResponse.class);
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
