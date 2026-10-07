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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreatePostgresqlDataContainerRequestBody {
    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("managed_postgresql_user_id")
    private UUID managedPostgresqlUserId;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreatePostgresqlDataContainerRequestBody() {}

    private CreatePostgresqlDataContainerRequestBody(Builder builder) {
        this.dataDockId = builder.dataDockId;
        this.managedPostgresqlUserId = builder.managedPostgresqlUserId;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreatePostgresqlDataContainerRequestBody}.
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
        builder.dataDockId = dataDockId;
        builder.managedPostgresqlUserId = managedPostgresqlUserId;
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code data_dock_id} property.
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * Managed PostgreSQL user whose credentials back the catalog. Must be a read-only (<code>viewer
     * </code>) user of a DBaaS cluster in the same organization — the console derives the
     * connection secret from the user's CRD status, so arbitrary secrets can no longer be linked.
     *
     * @return the value, never null
     */
    public UUID managedPostgresqlUserId() {
        return Utils.required(managedPostgresqlUserId, "managed_postgresql_user_id");
    }

    /**
     * Trino catalog name.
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
        CreatePostgresqlDataContainerRequestBody that =
                (CreatePostgresqlDataContainerRequestBody) o;
        return Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(managedPostgresqlUserId, that.managedPostgresqlUserId)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataDockId, managedPostgresqlUserId, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreatePostgresqlDataContainerRequestBody{"
                + "dataDockId="
                + dataDockId
                + ", managedPostgresqlUserId="
                + managedPostgresqlUserId
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreatePostgresqlDataContainerRequestBody}. */
    public static final class Builder {
        private UUID dataDockId;
        private UUID managedPostgresqlUserId;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * Managed PostgreSQL user whose credentials back the catalog. Must be a read-only (<code>
         * viewer</code>) user of a DBaaS cluster in the same organization — the console derives the
         * connection secret from the user's CRD status, so arbitrary secrets can no longer be
         * linked.
         *
         * @param managedPostgresqlUserId the value
         * @return this builder
         */
        public Builder managedPostgresqlUserId(UUID managedPostgresqlUserId) {
            this.managedPostgresqlUserId = managedPostgresqlUserId;
            return this;
        }

        /**
         * Trino catalog name.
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
         * The {@code CreatePostgresqlDataContainerRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreatePostgresqlDataContainerRequestBody build() {
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(managedPostgresqlUserId, "managed_postgresql_user_id");
            Utils.checkRequired(name, "name");
            return new CreatePostgresqlDataContainerRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreatePostgresqlDataContainerRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreatePostgresqlDataContainerRequestBody fromJson(String json) {
        return Utils.parse(json, CreatePostgresqlDataContainerRequestBody.class);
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
