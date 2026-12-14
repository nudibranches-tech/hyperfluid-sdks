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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An infrastructure resource of a place, from the ledger (a Postgres cluster or user, a bucket, a
 * secret). A Preview lists the secrets of every Preview of the product, which it shares.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlaceResourceView {
    @JsonProperty("attached")
    private Boolean attached;

    @JsonProperty("detached_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> detachedAt = JsonField.missing();

    @JsonProperty("key")
    private String key;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PlaceModelView> model = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("platform_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> platformId = JsonField.missing();

    @JsonProperty("state")
    private String state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlaceResourceView() {}

    private PlaceResourceView(Builder builder) {
        this.attached = builder.attached;
        this.detachedAt = builder.detachedAt;
        this.key = builder.key;
        this.kind = builder.kind;
        this.model = builder.model;
        this.name = builder.name;
        this.platformId = builder.platformId;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlaceResourceView}.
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
        builder.attached = attached;
        builder.detachedAt = detachedAt;
        builder.key = key;
        builder.kind = kind;
        builder.model = model;
        builder.name = name;
        builder.platformId = platformId;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * An organization resource the Spec attached (<code>existing</code>): Yggdrasil never deletes
     * it.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> attached() {
        return Optional.ofNullable(attached);
    }

    /**
     * Since when it outlives its place: a decommissioned Staging or Production keeps it until
     * "Delete data".
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> detachedAt() {
        return detachedAt.asOptional();
    }

    /**
     * The plan key: the resource id, or <code>&lt;id&gt;/user</code>.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * <code>postgres</code>, <code>postgres_user</code>, <code>bucket</code>, <code>secret</code>,
     * <code>model_key</code>.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code model} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PlaceModelView> model() {
        return model.asOptional();
    }

    /**
     * The platform's name of it (a secret's: <code>
     * ygg/&lt;product&gt;/&lt;prod|stg|preview&gt;/&lt;resource id&gt;</code>).
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code platform_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> platformId() {
        return platformId.asOptional();
    }

    /**
     * <code>provisioning</code>, <code>ready</code>, <code>failed</code>, <code>retained</code>,
     * <code>deleting</code>, or <code>awaiting_value</code>: a secret that holds no value yet (the
     * apps that read it wait; set it with <code>PUT …/secrets/{key}</code>).
     *
     * @return the value, never null
     */
    public String state() {
        return Utils.required(state, "state");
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
        PlaceResourceView that = (PlaceResourceView) o;
        return Objects.equals(attached, that.attached)
                && Objects.equals(detachedAt, that.detachedAt)
                && Objects.equals(key, that.key)
                && Objects.equals(kind, that.kind)
                && Objects.equals(model, that.model)
                && Objects.equals(name, that.name)
                && Objects.equals(platformId, that.platformId)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attached,
                detachedAt,
                key,
                kind,
                model,
                name,
                platformId,
                state,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PlaceResourceView{"
                + "attached="
                + attached
                + ", detachedAt="
                + detachedAt
                + ", key="
                + key
                + ", kind="
                + kind
                + ", model="
                + model
                + ", name="
                + name
                + ", platformId="
                + platformId
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlaceResourceView}. */
    public static final class Builder {
        private Boolean attached;
        private JsonField<OffsetDateTime> detachedAt = JsonField.missing();
        private String key;
        private String kind;
        private JsonField<PlaceModelView> model = JsonField.missing();
        private String name;
        private JsonField<String> platformId = JsonField.missing();
        private String state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * An organization resource the Spec attached (<code>existing</code>): Yggdrasil never
         * deletes it.
         *
         * @param attached the value
         * @return this builder
         */
        public Builder attached(Boolean attached) {
            this.attached = attached;
            return this;
        }

        /**
         * Since when it outlives its place: a decommissioned Staging or Production keeps it until
         * "Delete data".
         *
         * @param detachedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder detachedAt(OffsetDateTime detachedAt) {
            this.detachedAt = JsonField.ofNullable(detachedAt);
            return this;
        }

        /**
         * The plan key: the resource id, or <code>&lt;id&gt;/user</code>.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * <code>postgres</code>, <code>postgres_user</code>, <code>bucket</code>, <code>secret
         * </code>, <code>model_key</code>.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(PlaceModelView model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * The platform's name of it (a secret's: <code>
         * ygg/&lt;product&gt;/&lt;prod|stg|preview&gt;/&lt;resource id&gt;</code>).
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code platform_id} property.
         *
         * @param platformId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder platformId(String platformId) {
            this.platformId = JsonField.ofNullable(platformId);
            return this;
        }

        /**
         * <code>provisioning</code>, <code>ready</code>, <code>failed</code>, <code>retained</code>
         * , <code>deleting</code>, or <code>awaiting_value</code>: a secret that holds no value yet
         * (the apps that read it wait; set it with <code>PUT …/secrets/{key}</code>).
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(String state) {
            this.state = state;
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
         * The {@code PlaceResourceView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlaceResourceView build() {
            Utils.checkRequired(key, "key");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(state, "state");
            return new PlaceResourceView(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlaceResourceView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlaceResourceView fromJson(String json) {
        return Utils.parse(json, PlaceResourceView.class);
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
