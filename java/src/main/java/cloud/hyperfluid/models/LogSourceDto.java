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
 * A (pod, container) log source in scope, with a hit count — powers the logs explorer's source
 * dropdown (ADR-0020). Independent of the active search/level/source filters so the dropdown stays
 * stable.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LogSourceDto {
    @JsonProperty("container")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> container = JsonField.missing();

    @JsonProperty("hits")
    private Long hits;

    @JsonProperty("pod")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pod = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogSourceDto() {}

    private LogSourceDto(Builder builder) {
        this.container = builder.container;
        this.hits = builder.hits;
        this.pod = builder.pod;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogSourceDto}.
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
        builder.hits = hits;
        builder.pod = pod;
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
     * The {@code hits} property.
     *
     * @return the value, never null
     */
    public Long hits() {
        return Utils.required(hits, "hits");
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
        LogSourceDto that = (LogSourceDto) o;
        return Objects.equals(container, that.container)
                && Objects.equals(hits, that.hits)
                && Objects.equals(pod, that.pod)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(container, hits, pod, additionalProperties);
    }

    @Override
    public String toString() {
        return "LogSourceDto{"
                + "container="
                + container
                + ", hits="
                + hits
                + ", pod="
                + pod
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogSourceDto}. */
    public static final class Builder {
        private JsonField<String> container = JsonField.missing();
        private Long hits;
        private JsonField<String> pod = JsonField.missing();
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
         * The {@code hits} property.
         *
         * @param hits the value
         * @return this builder
         */
        public Builder hits(Long hits) {
            this.hits = hits;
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
         * The {@code LogSourceDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogSourceDto build() {
            Utils.checkRequired(hits, "hits");
            return new LogSourceDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogSourceDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogSourceDto fromJson(String json) {
        return Utils.parse(json, LogSourceDto.class);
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
