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
 * One previewable port. <code>declared</code> and <code>detected</code> are independent: a declared
 * port with nothing listening is still offered (the user may be about to start the dev server), and
 * a detected port nobody declared is offered too.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PreviewPort {
    @JsonProperty("declared")
    private Boolean declared;

    @JsonProperty("detected")
    private Boolean detected;

    @JsonProperty("port")
    private Integer port;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PreviewPort() {}

    private PreviewPort(Builder builder) {
        this.declared = builder.declared;
        this.detected = builder.detected;
        this.port = builder.port;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PreviewPort}.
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
        builder.declared = declared;
        builder.detected = detected;
        builder.port = port;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * In the workstation's <code>spec.preview.ports</code>.
     *
     * @return the value, never null
     */
    public Boolean declared() {
        return Utils.required(declared, "declared");
    }

    /**
     * Answering HTTP inside the pod right now, per <code>hf-ws-daemon</code>. Always <code>false
     * </code> when the daemon is unreachable — the console cannot tell "not listening" from "cannot
     * ask".
     *
     * @return the value, never null
     */
    public Boolean detected() {
        return Utils.required(detected, "detected");
    }

    /**
     * The {@code port} property.
     *
     * @return the value, never null
     */
    public Integer port() {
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
        PreviewPort that = (PreviewPort) o;
        return Objects.equals(declared, that.declared)
                && Objects.equals(detected, that.detected)
                && Objects.equals(port, that.port)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(declared, detected, port, additionalProperties);
    }

    @Override
    public String toString() {
        return "PreviewPort{"
                + "declared="
                + declared
                + ", detected="
                + detected
                + ", port="
                + port
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PreviewPort}. */
    public static final class Builder {
        private Boolean declared;
        private Boolean detected;
        private Integer port;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * In the workstation's <code>spec.preview.ports</code>.
         *
         * @param declared the value
         * @return this builder
         */
        public Builder declared(Boolean declared) {
            this.declared = declared;
            return this;
        }

        /**
         * Answering HTTP inside the pod right now, per <code>hf-ws-daemon</code>. Always <code>
         * false</code> when the daemon is unreachable — the console cannot tell "not listening"
         * from "cannot ask".
         *
         * @param detected the value
         * @return this builder
         */
        public Builder detected(Boolean detected) {
            this.detected = detected;
            return this;
        }

        /**
         * The {@code port} property.
         *
         * @param port the value
         * @return this builder
         */
        public Builder port(Integer port) {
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
         * The {@code PreviewPort}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PreviewPort build() {
            Utils.checkRequired(declared, "declared");
            Utils.checkRequired(detected, "detected");
            Utils.checkRequired(port, "port");
            return new PreviewPort(this);
        }
    }

    /**
     * Parse {@code json} as {@code PreviewPort}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PreviewPort fromJson(String json) {
        return Utils.parse(json, PreviewPort.class);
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
