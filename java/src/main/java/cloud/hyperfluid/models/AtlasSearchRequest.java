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
public final class AtlasSearchRequest {
    @JsonProperty("kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> kind = JsonField.missing();

    @JsonProperty("limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> limit = JsonField.missing();

    @JsonProperty("locale")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> locale = JsonField.missing();

    @JsonProperty("persona")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> persona = JsonField.missing();

    @JsonProperty("query")
    private String query;

    @JsonProperty("service")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> service = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasSearchRequest() {}

    private AtlasSearchRequest(Builder builder) {
        this.kind = builder.kind;
        this.limit = builder.limit;
        this.locale = builder.locale;
        this.persona = builder.persona;
        this.query = builder.query;
        this.service = builder.service;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasSearchRequest}.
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
        builder.limit = limit;
        builder.locale = locale;
        builder.persona = persona;
        builder.query = query;
        builder.service = service;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Filter before ranking and limiting results.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> kind() {
        return kind.asOptional();
    }

    /**
     * The {@code limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> limit() {
        return limit.asOptional();
    }

    /**
     * The {@code locale} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> locale() {
        return locale.asOptional();
    }

    /**
     * The {@code persona} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> persona() {
        return persona.asOptional();
    }

    /**
     * The {@code query} property.
     *
     * @return the value, never null
     */
    public String query() {
        return Utils.required(query, "query");
    }

    /**
     * The {@code service} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> service() {
        return service.asOptional();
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
        AtlasSearchRequest that = (AtlasSearchRequest) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(limit, that.limit)
                && Objects.equals(locale, that.locale)
                && Objects.equals(persona, that.persona)
                && Objects.equals(query, that.query)
                && Objects.equals(service, that.service)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, limit, locale, persona, query, service, additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasSearchRequest{"
                + "kind="
                + kind
                + ", limit="
                + limit
                + ", locale="
                + locale
                + ", persona="
                + persona
                + ", query="
                + query
                + ", service="
                + service
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasSearchRequest}. */
    public static final class Builder {
        private JsonField<String> kind = JsonField.missing();
        private JsonField<Long> limit = JsonField.missing();
        private JsonField<String> locale = JsonField.missing();
        private JsonField<String> persona = JsonField.missing();
        private String query;
        private JsonField<String> service = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Filter before ranking and limiting results.
         *
         * @param kind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = JsonField.ofNullable(kind);
            return this;
        }

        /**
         * The {@code limit} property.
         *
         * @param limit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = JsonField.ofNullable(limit);
            return this;
        }

        /**
         * The {@code locale} property.
         *
         * @param locale the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder locale(String locale) {
            this.locale = JsonField.ofNullable(locale);
            return this;
        }

        /**
         * The {@code persona} property.
         *
         * @param persona the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder persona(String persona) {
            this.persona = JsonField.ofNullable(persona);
            return this;
        }

        /**
         * The {@code query} property.
         *
         * @param query the value
         * @return this builder
         */
        public Builder query(String query) {
            this.query = query;
            return this;
        }

        /**
         * The {@code service} property.
         *
         * @param service the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder service(String service) {
            this.service = JsonField.ofNullable(service);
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
         * The {@code AtlasSearchRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasSearchRequest build() {
            Utils.checkRequired(query, "query");
            return new AtlasSearchRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasSearchRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasSearchRequest fromJson(String json) {
        return Utils.parse(json, AtlasSearchRequest.class);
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
