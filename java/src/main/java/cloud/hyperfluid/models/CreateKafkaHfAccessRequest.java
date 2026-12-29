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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateKafkaHfAccessRequest {
    @JsonProperty("client_id")
    private UUID clientId;

    @JsonProperty("full_access")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> fullAccess = JsonField.missing();

    @JsonProperty("grants")
    private List<KafkaGrantDto> grants;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateKafkaHfAccessRequest() {}

    private CreateKafkaHfAccessRequest(Builder builder) {
        this.clientId = builder.clientId;
        this.fullAccess = builder.fullAccess;
        this.grants = Utils.copyList(builder.grants);
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateKafkaHfAccessRequest}.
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
        builder.clientId = clientId;
        builder.fullAccess = fullAccess;
        builder.grants = Utils.mutableList(grants);
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * An application client of this Kafka service.
     *
     * @return the value, never null
     */
    public UUID clientId() {
        return Utils.required(clientId, "client_id");
    }

    /**
     * Every operation on every non-reserved topic, group and transactional id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> fullAccess() {
        return fullAccess.asOptional();
    }

    /**
     * Up to 100 grants. Platform-internal topics and groups are refused.
     *
     * @return the value, empty when unset
     */
    public Optional<List<KafkaGrantDto>> grants() {
        return Optional.ofNullable(grants);
    }

    /**
     * A DNS label of at most 63 characters that does not start with <code>sys-</code>.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
        CreateKafkaHfAccessRequest that = (CreateKafkaHfAccessRequest) o;
        return Objects.equals(clientId, that.clientId)
                && Objects.equals(fullAccess, that.fullAccess)
                && Objects.equals(grants, that.grants)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientId, fullAccess, grants, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateKafkaHfAccessRequest{"
                + "clientId="
                + clientId
                + ", fullAccess="
                + fullAccess
                + ", grants="
                + grants
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateKafkaHfAccessRequest}. */
    public static final class Builder {
        private UUID clientId;
        private JsonField<Boolean> fullAccess = JsonField.missing();
        private List<KafkaGrantDto> grants;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * An application client of this Kafka service.
         *
         * @param clientId the value
         * @return this builder
         */
        public Builder clientId(UUID clientId) {
            this.clientId = clientId;
            return this;
        }

        /**
         * Every operation on every non-reserved topic, group and transactional id.
         *
         * @param fullAccess the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fullAccess(Boolean fullAccess) {
            this.fullAccess = JsonField.ofNullable(fullAccess);
            return this;
        }

        /**
         * Up to 100 grants. Platform-internal topics and groups are refused.
         *
         * @param grants the value
         * @return this builder
         */
        public Builder grants(List<KafkaGrantDto> grants) {
            this.grants = Utils.mutableList(grants);
            return this;
        }

        /**
         * Adds an item to {@code grants}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantsItem(KafkaGrantDto item) {
            if (this.grants == null) {
                this.grants = new ArrayList<>();
            }
            this.grants.add(item);
            return this;
        }

        /**
         * A DNS label of at most 63 characters that does not start with <code>sys-</code>.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code CreateKafkaHfAccessRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateKafkaHfAccessRequest build() {
            Utils.checkRequired(clientId, "client_id");
            Utils.checkRequired(name, "name");
            return new CreateKafkaHfAccessRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateKafkaHfAccessRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateKafkaHfAccessRequest fromJson(String json) {
        return Utils.parse(json, CreateKafkaHfAccessRequest.class);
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
