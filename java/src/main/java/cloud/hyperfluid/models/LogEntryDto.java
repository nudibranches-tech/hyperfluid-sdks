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
public final class LogEntryDto {
    @JsonProperty("container")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> container = JsonField.missing();

    @JsonProperty("message")
    private String message;

    @JsonProperty("namespace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> namespace = JsonField.missing();

    @JsonProperty("pod")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pod = JsonField.missing();

    @JsonProperty("stream")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> stream = JsonField.missing();

    @JsonProperty("ts")
    private String ts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogEntryDto() {}

    private LogEntryDto(Builder builder) {
        this.container = builder.container;
        this.message = builder.message;
        this.namespace = builder.namespace;
        this.pod = builder.pod;
        this.stream = builder.stream;
        this.ts = builder.ts;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogEntryDto}.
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
        builder.container = container;
        builder.message = message;
        builder.namespace = namespace;
        builder.pod = pod;
        builder.stream = stream;
        builder.ts = ts;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code container} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> container() {
        return container.asOptional();
    }

    /**
     * The {@code message} property.
     *
     * @return the value, never null
     */
    public String message() {
        return Utils.required(message, "message");
    }

    /**
     * The {@code namespace} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> namespace() {
        return namespace.asOptional();
    }

    /**
     * The {@code pod} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> pod() {
        return pod.asOptional();
    }

    /**
     * <code>stdout</code> | <code>stderr</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> stream() {
        return stream.asOptional();
    }

    /**
     * RFC3339 timestamp.
     *
     * @return the value, never null
     */
    public String ts() {
        return Utils.required(ts, "ts");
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
        LogEntryDto that = (LogEntryDto) o;
        return Objects.equals(container, that.container)
                && Objects.equals(message, that.message)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(pod, that.pod)
                && Objects.equals(stream, that.stream)
                && Objects.equals(ts, that.ts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(container, message, namespace, pod, stream, ts, additionalProperties);
    }

    @Override
    public String toString() {
        return "LogEntryDto{"
                + "container="
                + container
                + ", message="
                + message
                + ", namespace="
                + namespace
                + ", pod="
                + pod
                + ", stream="
                + stream
                + ", ts="
                + ts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogEntryDto}. */
    public static final class Builder {
        private JsonField<String> container = JsonField.missing();
        private String message;
        private JsonField<String> namespace = JsonField.missing();
        private JsonField<String> pod = JsonField.missing();
        private JsonField<String> stream = JsonField.missing();
        private String ts;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code container} property.
         *
         * @param container the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder container(String container) {
            this.container = JsonField.ofNullable(container);
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * The {@code namespace} property.
         *
         * @param namespace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = JsonField.ofNullable(namespace);
            return this;
        }

        /**
         * The {@code pod} property.
         *
         * @param pod the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pod(String pod) {
            this.pod = JsonField.ofNullable(pod);
            return this;
        }

        /**
         * <code>stdout</code> | <code>stderr</code>.
         *
         * @param stream the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stream(String stream) {
            this.stream = JsonField.ofNullable(stream);
            return this;
        }

        /**
         * RFC3339 timestamp.
         *
         * @param ts the value
         * @return this builder
         */
        public Builder ts(String ts) {
            this.ts = ts;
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
         * The {@code LogEntryDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogEntryDto build() {
            Utils.checkRequired(message, "message");
            Utils.checkRequired(ts, "ts");
            return new LogEntryDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogEntryDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogEntryDto fromJson(String json) {
        return Utils.parse(json, LogEntryDto.class);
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
