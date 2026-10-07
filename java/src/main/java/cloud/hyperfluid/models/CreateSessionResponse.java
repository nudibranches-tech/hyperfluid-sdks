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
public final class CreateSessionResponse {
    @JsonProperty("catalog_id")
    private String catalogId;

    @JsonProperty("id")
    private String id;

    @JsonProperty("workspace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SessionWorkspace> workspace = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateSessionResponse() {}

    private CreateSessionResponse(Builder builder) {
        this.catalogId = builder.catalogId;
        this.id = builder.id;
        this.workspace = builder.workspace;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateSessionResponse}.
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
        builder.catalogId = catalogId;
        builder.id = id;
        builder.workspace = workspace;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code catalog_id} property.
     *
     * @return the value, never null
     */
    public String catalogId() {
        return Utils.required(catalogId, "catalog_id");
    }

    /**
     * Opencode session id (forwarded verbatim from the upstream response). Named <code>id</code> so
     * the frontend's <code>AgentSession</code> shape lines up with both this create response and
     * the normalized session list.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code workspace} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SessionWorkspace> workspace() {
        return workspace.asOptional();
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
        CreateSessionResponse that = (CreateSessionResponse) o;
        return Objects.equals(catalogId, that.catalogId)
                && Objects.equals(id, that.id)
                && Objects.equals(workspace, that.workspace)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(catalogId, id, workspace, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateSessionResponse{"
                + "catalogId="
                + catalogId
                + ", id="
                + id
                + ", workspace="
                + workspace
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateSessionResponse}. */
    public static final class Builder {
        private String catalogId;
        private String id;
        private JsonField<SessionWorkspace> workspace = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code catalog_id} property.
         *
         * @param catalogId the value
         * @return this builder
         */
        public Builder catalogId(String catalogId) {
            this.catalogId = catalogId;
            return this;
        }

        /**
         * Opencode session id (forwarded verbatim from the upstream response). Named <code>id
         * </code> so the frontend's <code>AgentSession</code> shape lines up with both this create
         * response and the normalized session list.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code workspace} property.
         *
         * @param workspace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder workspace(SessionWorkspace workspace) {
            this.workspace = JsonField.ofNullable(workspace);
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
         * The {@code CreateSessionResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateSessionResponse build() {
            Utils.checkRequired(catalogId, "catalog_id");
            Utils.checkRequired(id, "id");
            return new CreateSessionResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateSessionResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateSessionResponse fromJson(String json) {
        return Utils.parse(json, CreateSessionResponse.class);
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
