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
public final class ArgocdResourceDiff {
    @JsonProperty("changes")
    private List<ArgocdFieldChange> changes;

    @JsonProperty("container_app_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> containerAppId = JsonField.missing();

    @JsonProperty("group")
    private String group;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("namespace")
    private String namespace;

    @JsonProperty("secret")
    private Boolean secret;

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdResourceDiff() {}

    private ArgocdResourceDiff(Builder builder) {
        this.changes = Utils.copyList(builder.changes);
        this.containerAppId = builder.containerAppId;
        this.group = builder.group;
        this.kind = builder.kind;
        this.name = builder.name;
        this.namespace = builder.namespace;
        this.secret = builder.secret;
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdResourceDiff}.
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
        builder.changes = Utils.mutableList(changes);
        builder.containerAppId = containerAppId;
        builder.group = group;
        builder.kind = kind;
        builder.name = name;
        builder.namespace = namespace;
        builder.secret = secret;
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code changes} property.
     *
     * @return the value, never null
     */
    public List<ArgocdFieldChange> changes() {
        return Utils.required(changes, "changes");
    }

    /**
     * The {@code container_app_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> containerAppId() {
        return containerAppId.asOptional();
    }

    /**
     * The {@code group} property.
     *
     * @return the value, never null
     */
    public String group() {
        return Utils.required(group, "group");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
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
     * The {@code namespace} property.
     *
     * @return the value, never null
     */
    public String namespace() {
        return Utils.required(namespace, "namespace");
    }

    /**
     * A Secret: it differs, and nothing of it is shown.
     *
     * @return the value, never null
     */
    public Boolean secret() {
        return Utils.required(secret, "secret");
    }

    /**
     * The resource has more changes than were kept.
     *
     * @return the value, never null
     */
    public Boolean truncated() {
        return Utils.required(truncated, "truncated");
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
        ArgocdResourceDiff that = (ArgocdResourceDiff) o;
        return Objects.equals(changes, that.changes)
                && Objects.equals(containerAppId, that.containerAppId)
                && Objects.equals(group, that.group)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(secret, that.secret)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                changes,
                containerAppId,
                group,
                kind,
                name,
                namespace,
                secret,
                truncated,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdResourceDiff{"
                + "changes="
                + changes
                + ", containerAppId="
                + containerAppId
                + ", group="
                + group
                + ", kind="
                + kind
                + ", name="
                + name
                + ", namespace="
                + namespace
                + ", secret="
                + secret
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdResourceDiff}. */
    public static final class Builder {
        private List<ArgocdFieldChange> changes;
        private JsonField<UUID> containerAppId = JsonField.missing();
        private String group;
        private String kind;
        private String name;
        private String namespace;
        private Boolean secret;
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code changes} property.
         *
         * @param changes the value
         * @return this builder
         */
        public Builder changes(List<ArgocdFieldChange> changes) {
            this.changes = Utils.mutableList(changes);
            return this;
        }

        /**
         * Adds an item to {@code changes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChangesItem(ArgocdFieldChange item) {
            if (this.changes == null) {
                this.changes = new ArrayList<>();
            }
            this.changes.add(item);
            return this;
        }

        /**
         * The {@code container_app_id} property.
         *
         * @param containerAppId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder containerAppId(UUID containerAppId) {
            this.containerAppId = JsonField.ofNullable(containerAppId);
            return this;
        }

        /**
         * The {@code group} property.
         *
         * @param group the value
         * @return this builder
         */
        public Builder group(String group) {
            this.group = group;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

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
         * The {@code namespace} property.
         *
         * @param namespace the value
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * A Secret: it differs, and nothing of it is shown.
         *
         * @param secret the value
         * @return this builder
         */
        public Builder secret(Boolean secret) {
            this.secret = secret;
            return this;
        }

        /**
         * The resource has more changes than were kept.
         *
         * @param truncated the value
         * @return this builder
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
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
         * The {@code ArgocdResourceDiff}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdResourceDiff build() {
            Utils.checkRequired(changes, "changes");
            Utils.checkRequired(group, "group");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(namespace, "namespace");
            Utils.checkRequired(secret, "secret");
            Utils.checkRequired(truncated, "truncated");
            return new ArgocdResourceDiff(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdResourceDiff}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdResourceDiff fromJson(String json) {
        return Utils.parse(json, ArgocdResourceDiff.class);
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
