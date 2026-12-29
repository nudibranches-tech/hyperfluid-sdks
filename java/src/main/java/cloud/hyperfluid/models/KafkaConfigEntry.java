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
public final class KafkaConfigEntry {
    @JsonProperty("name")
    private String name;

    @JsonProperty("read_only")
    private Boolean readOnly;

    @JsonProperty("sensitive")
    private Boolean sensitive;

    @JsonProperty("source")
    private String source;

    @JsonProperty("value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> value = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaConfigEntry() {}

    private KafkaConfigEntry(Builder builder) {
        this.name = builder.name;
        this.readOnly = builder.readOnly;
        this.sensitive = builder.sensitive;
        this.source = builder.source;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaConfigEntry}.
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
        builder.name = name;
        builder.readOnly = readOnly;
        builder.sensitive = sensitive;
        builder.source = source;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code read_only} property.
     *
     * @return the value, never null
     */
    public Boolean readOnly() {
        return Utils.required(readOnly, "read_only");
    }

    /**
     * The {@code sensitive} property.
     *
     * @return the value, never null
     */
    public Boolean sensitive() {
        return Utils.required(sensitive, "sensitive");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public String source() {
        return Utils.required(source, "source");
    }

    /**
     * Absent for a sensitive entry.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> value() {
        return value.asOptional();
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
        KafkaConfigEntry that = (KafkaConfigEntry) o;
        return Objects.equals(name, that.name)
                && Objects.equals(readOnly, that.readOnly)
                && Objects.equals(sensitive, that.sensitive)
                && Objects.equals(source, that.source)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, readOnly, sensitive, source, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaConfigEntry{"
                + "name="
                + name
                + ", readOnly="
                + readOnly
                + ", sensitive="
                + sensitive
                + ", source="
                + source
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaConfigEntry}. */
    public static final class Builder {
        private String name;
        private Boolean readOnly;
        private Boolean sensitive;
        private String source;
        private JsonField<String> value = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code read_only} property.
         *
         * @param readOnly the value
         * @return this builder
         */
        public Builder readOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }

        /**
         * The {@code sensitive} property.
         *
         * @param sensitive the value
         * @return this builder
         */
        public Builder sensitive(Boolean sensitive) {
            this.sensitive = sensitive;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * Absent for a sensitive entry.
         *
         * @param value the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder value(String value) {
            this.value = JsonField.ofNullable(value);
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
         * The {@code KafkaConfigEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaConfigEntry build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(readOnly, "read_only");
            Utils.checkRequired(sensitive, "sensitive");
            Utils.checkRequired(source, "source");
            return new KafkaConfigEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaConfigEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaConfigEntry fromJson(String json) {
        return Utils.parse(json, KafkaConfigEntry.class);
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
