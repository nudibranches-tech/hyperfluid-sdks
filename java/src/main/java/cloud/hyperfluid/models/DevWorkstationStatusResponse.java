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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DevWorkstationStatusResponse {
    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("pod_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> podName = JsonField.missing();

    @JsonProperty("pod_namespace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> podNamespace = JsonField.missing();

    @JsonProperty("template_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> templateRef = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DevWorkstationStatusResponse() {}

    private DevWorkstationStatusResponse(Builder builder) {
        this.message = builder.message;
        this.phase = builder.phase;
        this.podName = builder.podName;
        this.podNamespace = builder.podNamespace;
        this.templateRef = builder.templateRef;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DevWorkstationStatusResponse}.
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
        builder.message = message;
        builder.phase = phase;
        builder.podName = podName;
        builder.podNamespace = podNamespace;
        builder.templateRef = templateRef;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The {@code pod_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> podName() {
        return podName.asOptional();
    }

    /**
     * The {@code pod_namespace} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> podNamespace() {
        return podNamespace.asOptional();
    }

    /**
     * <code>WorkstationTemplate</code> name the workstation was created from. <code>None</code> =
     * platform default base.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> templateRef() {
        return templateRef.asOptional();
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
        DevWorkstationStatusResponse that = (DevWorkstationStatusResponse) o;
        return Objects.equals(message, that.message)
                && Objects.equals(phase, that.phase)
                && Objects.equals(podName, that.podName)
                && Objects.equals(podNamespace, that.podNamespace)
                && Objects.equals(templateRef, that.templateRef)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                message, phase, podName, podNamespace, templateRef, additionalProperties);
    }

    @Override
    public String toString() {
        return "DevWorkstationStatusResponse{"
                + "message="
                + message
                + ", phase="
                + phase
                + ", podName="
                + podName
                + ", podNamespace="
                + podNamespace
                + ", templateRef="
                + templateRef
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DevWorkstationStatusResponse}. */
    public static final class Builder {
        private JsonField<String> message = JsonField.missing();
        private String phase;
        private JsonField<String> podName = JsonField.missing();
        private JsonField<String> podNamespace = JsonField.missing();
        private JsonField<String> templateRef = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The {@code pod_name} property.
         *
         * @param podName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder podName(String podName) {
            this.podName = JsonField.ofNullable(podName);
            return this;
        }

        /**
         * The {@code pod_namespace} property.
         *
         * @param podNamespace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder podNamespace(String podNamespace) {
            this.podNamespace = JsonField.ofNullable(podNamespace);
            return this;
        }

        /**
         * <code>WorkstationTemplate</code> name the workstation was created from. <code>None</code>
         * = platform default base.
         *
         * @param templateRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder templateRef(String templateRef) {
            this.templateRef = JsonField.ofNullable(templateRef);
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
         * The {@code DevWorkstationStatusResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DevWorkstationStatusResponse build() {
            Utils.checkRequired(phase, "phase");
            return new DevWorkstationStatusResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DevWorkstationStatusResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DevWorkstationStatusResponse fromJson(String json) {
        return Utils.parse(json, DevWorkstationStatusResponse.class);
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
