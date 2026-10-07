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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IssueScopedS3KeyRequest {
    @JsonProperty("label")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> label = JsonField.missing();

    @JsonProperty("permissions")
    private List<String> permissions;

    @JsonProperty("scopes")
    private List<ScopedBucketRequest> scopes;

    @JsonProperty("zone_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> zoneId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IssueScopedS3KeyRequest() {}

    private IssueScopedS3KeyRequest(Builder builder) {
        this.label = builder.label;
        this.permissions = Utils.copyList(builder.permissions);
        this.scopes = Utils.copyList(builder.scopes);
        this.zoneId = builder.zoneId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IssueScopedS3KeyRequest}.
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
        builder.label = label;
        builder.permissions = Utils.mutableList(permissions);
        builder.scopes = Utils.mutableList(scopes);
        builder.zoneId = zoneId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code label} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> label() {
        return label.asOptional();
    }

    /**
     * The S3 verbs to grant, shared across every bucket in <code>scopes</code>, as permission keys
     * (e.g. <code>bucket:read_objects</code>). Must be a non-empty subset of the data-plane verbs;
     * control-plane verbs are refused.
     *
     * @return the value, never null
     */
    public List<String> permissions() {
        return Utils.required(permissions, "permissions");
    }

    /**
     * The buckets (and, per bucket, optional prefixes within it) the key is confined to. At least
     * one is required. Every bucket here is resolved under the SAME gateway target (see <code>
     * issue_scoped_s3_key</code>'s doc comment) -- one zone, one Ceph tenant -- so they must all
     * live in that one zone; the frontend enforces this by only offering same-zone buckets.
     *
     * @return the value, never null
     */
    public List<ScopedBucketRequest> scopes() {
        return Utils.required(scopes, "scopes");
    }

    /**
     * The {@code zone_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> zoneId() {
        return zoneId.asOptional();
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
        IssueScopedS3KeyRequest that = (IssueScopedS3KeyRequest) o;
        return Objects.equals(label, that.label)
                && Objects.equals(permissions, that.permissions)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(zoneId, that.zoneId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(label, permissions, scopes, zoneId, additionalProperties);
    }

    @Override
    public String toString() {
        return "IssueScopedS3KeyRequest{"
                + "label="
                + label
                + ", permissions="
                + permissions
                + ", scopes="
                + scopes
                + ", zoneId="
                + zoneId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IssueScopedS3KeyRequest}. */
    public static final class Builder {
        private JsonField<String> label = JsonField.missing();
        private List<String> permissions;
        private List<ScopedBucketRequest> scopes;
        private JsonField<String> zoneId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code label} property.
         *
         * @param label the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder label(String label) {
            this.label = JsonField.ofNullable(label);
            return this;
        }

        /**
         * The S3 verbs to grant, shared across every bucket in <code>scopes</code>, as permission
         * keys (e.g. <code>bucket:read_objects</code>). Must be a non-empty subset of the
         * data-plane verbs; control-plane verbs are refused.
         *
         * @param permissions the value
         * @return this builder
         */
        public Builder permissions(List<String> permissions) {
            this.permissions = Utils.mutableList(permissions);
            return this;
        }

        /**
         * Adds an item to {@code permissions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPermissionsItem(String item) {
            if (this.permissions == null) {
                this.permissions = new ArrayList<>();
            }
            this.permissions.add(item);
            return this;
        }

        /**
         * The buckets (and, per bucket, optional prefixes within it) the key is confined to. At
         * least one is required. Every bucket here is resolved under the SAME gateway target (see
         * <code>issue_scoped_s3_key</code>'s doc comment) -- one zone, one Ceph tenant -- so they
         * must all live in that one zone; the frontend enforces this by only offering same-zone
         * buckets.
         *
         * @param scopes the value
         * @return this builder
         */
        public Builder scopes(List<ScopedBucketRequest> scopes) {
            this.scopes = Utils.mutableList(scopes);
            return this;
        }

        /**
         * Adds an item to {@code scopes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopesItem(ScopedBucketRequest item) {
            if (this.scopes == null) {
                this.scopes = new ArrayList<>();
            }
            this.scopes.add(item);
            return this;
        }

        /**
         * The {@code zone_id} property.
         *
         * @param zoneId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = JsonField.ofNullable(zoneId);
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
         * The {@code IssueScopedS3KeyRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IssueScopedS3KeyRequest build() {
            Utils.checkRequired(permissions, "permissions");
            Utils.checkRequired(scopes, "scopes");
            return new IssueScopedS3KeyRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code IssueScopedS3KeyRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IssueScopedS3KeyRequest fromJson(String json) {
        return Utils.parse(json, IssueScopedS3KeyRequest.class);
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
