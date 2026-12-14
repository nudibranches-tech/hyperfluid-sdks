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
 * "Keep" one or more proposed edits (each as the Builder wrote it, or with the person's own words),
 * or "Keep and build".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KeepProposalRequest {
    @JsonProperty("build")
    private Boolean build_;

    @JsonProperty("edits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<KeptEdit>> edits = JsonField.missing();

    @JsonProperty("keys")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> keys = JsonField.missing();

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> version = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KeepProposalRequest() {}

    private KeepProposalRequest(Builder builder) {
        this.build_ = builder.build_;
        this.edits = builder.edits.map(Utils::copyList);
        this.keys = builder.keys.map(Utils::copyList);
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KeepProposalRequest}.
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
        builder.build_ = build_;
        builder.edits = edits.map(Utils::mutableList);
        builder.keys = keys.map(Utils::mutableList);
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Keep and build: once the edits are written, the edits not kept are dropped and the
     * instruction becomes a Plan revision with a Task for it, then a run.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> build_() {
        return Optional.ofNullable(build_);
    }

    /**
     * The edits to keep; every edit still proposed when absent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<KeptEdit>> edits() {
        return edits.asOptional();
    }

    /**
     * The items to keep as the Builder wrote them, by the key their delta names (<code>
     * &lt;node&gt;/&lt;kind&gt;/&lt;id&gt;</code>): what a row of the Change's Spec tab sends.
     * Added to <code>edits</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> keys() {
        return keys.asOptional();
    }

    /**
     * The proposal's <code>version</code> as the person read it. Required to keep every edit
     * (neither <code>edits</code> nor <code>keys</code>); when given, a proposal whose edits
     * changed since (a run added some, a person dropped some) is refused, 409 <code>proposal_moved
     * </code>, so nothing the person never saw is kept, nor dropped by "Keep and build".
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> version() {
        return version.asOptional();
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
        KeepProposalRequest that = (KeepProposalRequest) o;
        return Objects.equals(build_, that.build_)
                && Objects.equals(edits, that.edits)
                && Objects.equals(keys, that.keys)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(build_, edits, keys, version, additionalProperties);
    }

    @Override
    public String toString() {
        return "KeepProposalRequest{"
                + "build_="
                + build_
                + ", edits="
                + edits
                + ", keys="
                + keys
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KeepProposalRequest}. */
    public static final class Builder {
        private Boolean build_;
        private JsonField<List<KeptEdit>> edits = JsonField.missing();
        private JsonField<List<String>> keys = JsonField.missing();
        private JsonField<String> version = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Keep and build: once the edits are written, the edits not kept are dropped and the
         * instruction becomes a Plan revision with a Task for it, then a run.
         *
         * @param build_ the value
         * @return this builder
         */
        public Builder build_(Boolean build_) {
            this.build_ = build_;
            return this;
        }

        /**
         * The edits to keep; every edit still proposed when absent.
         *
         * @param edits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder edits(List<KeptEdit> edits) {
            this.edits = JsonField.ofNullable(Utils.mutableList(edits));
            return this;
        }

        /**
         * Adds an item to {@code edits}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEditsItem(KeptEdit item) {
            List<KeptEdit> items = this.edits.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.edits = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The items to keep as the Builder wrote them, by the key their delta names (<code>
         * &lt;node&gt;/&lt;kind&gt;/&lt;id&gt;</code>): what a row of the Change's Spec tab sends.
         * Added to <code>edits</code>.
         *
         * @param keys the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder keys(List<String> keys) {
            this.keys = JsonField.ofNullable(Utils.mutableList(keys));
            return this;
        }

        /**
         * Adds an item to {@code keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKeysItem(String item) {
            List<String> items = this.keys.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.keys = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The proposal's <code>version</code> as the person read it. Required to keep every edit
         * (neither <code>edits</code> nor <code>keys</code>); when given, a proposal whose edits
         * changed since (a run added some, a person dropped some) is refused, 409 <code>
         * proposal_moved</code>, so nothing the person never saw is kept, nor dropped by "Keep and
         * build".
         *
         * @param version the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder version(String version) {
            this.version = JsonField.ofNullable(version);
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
         * The {@code KeepProposalRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KeepProposalRequest build() {
            return new KeepProposalRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code KeepProposalRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KeepProposalRequest fromJson(String json) {
        return Utils.parse(json, KeepProposalRequest.class);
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
