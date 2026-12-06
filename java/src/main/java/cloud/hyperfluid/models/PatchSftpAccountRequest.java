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

/**
 * Unknown fields are refused, the immutable <code>login</code> included: a change the account
 * cannot take is never answered 200 as if it had been made.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PatchSftpAccountRequest {
    @JsonProperty("access")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SftpAccess> access = JsonField.missing();

    @JsonProperty("allowed_source_cidrs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> allowedSourceCidrs = JsonField.missing();

    @JsonProperty("bucket")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bucket = JsonField.missing();

    @JsonProperty("prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> prefix = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchSftpAccountRequest() {}

    private PatchSftpAccountRequest(Builder builder) {
        this.access = builder.access;
        this.allowedSourceCidrs = builder.allowedSourceCidrs.map(Utils::copyList);
        this.bucket = builder.bucket;
        this.prefix = builder.prefix;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchSftpAccountRequest}.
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
        builder.access = access;
        builder.allowedSourceCidrs = allowedSourceCidrs.map(Utils::mutableList);
        builder.bucket = bucket;
        builder.prefix = prefix;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SftpAccess> access() {
        return access.asOptional();
    }

    /**
     * Absent leaves the restriction alone; <code>null</code> lifts it; <code>[]</code> allows no
     * source.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> allowedSourceCidrs() {
        return allowedSourceCidrs.asOptional();
    }

    /**
     * The {@code bucket} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bucket() {
        return bucket.asOptional();
    }

    /**
     * The {@code prefix} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> prefix() {
        return prefix.asOptional();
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
        PatchSftpAccountRequest that = (PatchSftpAccountRequest) o;
        return Objects.equals(access, that.access)
                && Objects.equals(allowedSourceCidrs, that.allowedSourceCidrs)
                && Objects.equals(bucket, that.bucket)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(access, allowedSourceCidrs, bucket, prefix, additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchSftpAccountRequest{"
                + "access="
                + access
                + ", allowedSourceCidrs="
                + allowedSourceCidrs
                + ", bucket="
                + bucket
                + ", prefix="
                + prefix
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PatchSftpAccountRequest}. */
    public static final class Builder {
        private JsonField<SftpAccess> access = JsonField.missing();
        private JsonField<List<String>> allowedSourceCidrs = JsonField.missing();
        private JsonField<String> bucket = JsonField.missing();
        private JsonField<String> prefix = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder access(SftpAccess access) {
            this.access = JsonField.ofNullable(access);
            return this;
        }

        /**
         * Absent leaves the restriction alone; <code>null</code> lifts it; <code>[]</code> allows
         * no source.
         *
         * @param allowedSourceCidrs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder allowedSourceCidrs(List<String> allowedSourceCidrs) {
            this.allowedSourceCidrs = JsonField.ofNullable(Utils.mutableList(allowedSourceCidrs));
            return this;
        }

        /**
         * Adds an item to {@code allowed_source_cidrs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowedSourceCidrsItem(String item) {
            List<String> items = this.allowedSourceCidrs.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.allowedSourceCidrs = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code bucket} property.
         *
         * @param bucket the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucket(String bucket) {
            this.bucket = JsonField.ofNullable(bucket);
            return this;
        }

        /**
         * The {@code prefix} property.
         *
         * @param prefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = JsonField.ofNullable(prefix);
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
         * The {@code PatchSftpAccountRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchSftpAccountRequest build() {
            return new PatchSftpAccountRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchSftpAccountRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchSftpAccountRequest fromJson(String json) {
        return Utils.parse(json, PatchSftpAccountRequest.class);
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
