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
 * Where a <code>ContainerApp</code> serves its Prometheus metrics.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerAppMetrics {
    @JsonProperty("path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> path = JsonField.missing();

    @JsonProperty("port")
    private String port;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppMetrics() {}

    private ContainerAppMetrics(Builder builder) {
        this.path = builder.path;
        this.port = builder.port;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppMetrics}.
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
        builder.path = path;
        builder.port = port;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * HTTP path of the metrics endpoint. Absent means <code>/metrics</code>; the default is
     * resolved by the operator at reconcile time and never written into the spec, so it can change
     * without leaving existing apps frozen on the old value. Must start with <code>/</code> and
     * contain no whitespace.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> path() {
        return path.asOptional();
    }

    /**
     * Name of the <code>network.ports</code> entry serving the metrics endpoint (e.g. <code>metrics
     * </code>). Must be a declared port; the operator resolves it to the container port number.
     *
     * @return the value, never null
     */
    public String port() {
        return Utils.required(port, "port");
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
        ContainerAppMetrics that = (ContainerAppMetrics) o;
        return Objects.equals(path, that.path)
                && Objects.equals(port, that.port)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(path, port, additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppMetrics{"
                + "path="
                + path
                + ", port="
                + port
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppMetrics}. */
    public static final class Builder {
        private JsonField<String> path = JsonField.missing();
        private String port;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * HTTP path of the metrics endpoint. Absent means <code>/metrics</code>; the default is
         * resolved by the operator at reconcile time and never written into the spec, so it can
         * change without leaving existing apps frozen on the old value. Must start with <code>/
         * </code> and contain no whitespace.
         *
         * @param path the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder path(String path) {
            this.path = JsonField.ofNullable(path);
            return this;
        }

        /**
         * Name of the <code>network.ports</code> entry serving the metrics endpoint (e.g. <code>
         * metrics</code>). Must be a declared port; the operator resolves it to the container port
         * number.
         *
         * @param port the value
         * @return this builder
         */
        public Builder port(String port) {
            this.port = port;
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
         * The {@code ContainerAppMetrics}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppMetrics build() {
            Utils.checkRequired(port, "port");
            return new ContainerAppMetrics(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppMetrics}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppMetrics fromJson(String json) {
        return Utils.parse(json, ContainerAppMetrics.class);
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
