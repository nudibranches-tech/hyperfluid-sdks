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
 * Unknown fields are refused: a misspelt <code>allowed_source_cidrs</code> would otherwise create
 * an unrestricted account.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateSftpAccountRequest {
    @JsonProperty("access")
    private SftpAccess access;

    @JsonProperty("allowed_source_cidrs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> allowedSourceCidrs = JsonField.missing();

    @JsonProperty("authorized_keys")
    private List<SftpKeyInput> authorizedKeys;

    @JsonProperty("bucket")
    private String bucket;

    @JsonProperty("login")
    private String login;

    @JsonProperty("prefix")
    private String prefix;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateSftpAccountRequest() {}

    private CreateSftpAccountRequest(Builder builder) {
        this.access = builder.access;
        this.allowedSourceCidrs = builder.allowedSourceCidrs.map(Utils::copyList);
        this.authorizedKeys = Utils.copyList(builder.authorizedKeys);
        this.bucket = builder.bucket;
        this.login = builder.login;
        this.prefix = builder.prefix;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateSftpAccountRequest}.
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
        builder.authorizedKeys = Utils.mutableList(authorizedKeys);
        builder.bucket = bucket;
        builder.login = login;
        builder.prefix = prefix;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, never null
     */
    public SftpAccess access() {
        return Utils.required(access, "access");
    }

    /**
     * Absent: no restriction. <code>[]</code>: no source allowed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> allowedSourceCidrs() {
        return allowedSourceCidrs.asOptional();
    }

    /**
     * At least one.
     *
     * @return the value, never null
     */
    public List<SftpKeyInput> authorizedKeys() {
        return Utils.required(authorizedKeys, "authorized_keys");
    }

    /**
     * An existing bucket of this environment.
     *
     * @return the value, never null
     */
    public String bucket() {
        return Utils.required(bucket, "bucket");
    }

    /**
     * <code>^[a-z0-9][a-z0-9._-]{0,63}$</code>, unique in the organization, immutable.
     *
     * @return the value, never null
     */
    public String login() {
        return Utils.required(login, "login");
    }

    /**
     * Empty (the whole bucket), or canonical and <code>/</code>-terminated.
     *
     * @return the value, empty when unset
     */
    public Optional<String> prefix() {
        return Optional.ofNullable(prefix);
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
        CreateSftpAccountRequest that = (CreateSftpAccountRequest) o;
        return Objects.equals(access, that.access)
                && Objects.equals(allowedSourceCidrs, that.allowedSourceCidrs)
                && Objects.equals(authorizedKeys, that.authorizedKeys)
                && Objects.equals(bucket, that.bucket)
                && Objects.equals(login, that.login)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                access,
                allowedSourceCidrs,
                authorizedKeys,
                bucket,
                login,
                prefix,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateSftpAccountRequest{"
                + "access="
                + access
                + ", allowedSourceCidrs="
                + allowedSourceCidrs
                + ", authorizedKeys="
                + authorizedKeys
                + ", bucket="
                + bucket
                + ", login="
                + login
                + ", prefix="
                + prefix
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateSftpAccountRequest}. */
    public static final class Builder {
        private SftpAccess access;
        private JsonField<List<String>> allowedSourceCidrs = JsonField.missing();
        private List<SftpKeyInput> authorizedKeys;
        private String bucket;
        private String login;
        private String prefix;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value
         * @return this builder
         */
        public Builder access(SftpAccess access) {
            this.access = access;
            return this;
        }

        /**
         * Absent: no restriction. <code>[]</code>: no source allowed.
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
         * At least one.
         *
         * @param authorizedKeys the value
         * @return this builder
         */
        public Builder authorizedKeys(List<SftpKeyInput> authorizedKeys) {
            this.authorizedKeys = Utils.mutableList(authorizedKeys);
            return this;
        }

        /**
         * Adds an item to {@code authorized_keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAuthorizedKeysItem(SftpKeyInput item) {
            if (this.authorizedKeys == null) {
                this.authorizedKeys = new ArrayList<>();
            }
            this.authorizedKeys.add(item);
            return this;
        }

        /**
         * An existing bucket of this environment.
         *
         * @param bucket the value
         * @return this builder
         */
        public Builder bucket(String bucket) {
            this.bucket = bucket;
            return this;
        }

        /**
         * <code>^[a-z0-9][a-z0-9._-]{0,63}$</code>, unique in the organization, immutable.
         *
         * @param login the value
         * @return this builder
         */
        public Builder login(String login) {
            this.login = login;
            return this;
        }

        /**
         * Empty (the whole bucket), or canonical and <code>/</code>-terminated.
         *
         * @param prefix the value
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = prefix;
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
         * The {@code CreateSftpAccountRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateSftpAccountRequest build() {
            Utils.checkRequired(access, "access");
            Utils.checkRequired(authorizedKeys, "authorized_keys");
            Utils.checkRequired(bucket, "bucket");
            Utils.checkRequired(login, "login");
            return new CreateSftpAccountRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateSftpAccountRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateSftpAccountRequest fromJson(String json) {
        return Utils.parse(json, CreateSftpAccountRequest.class);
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
