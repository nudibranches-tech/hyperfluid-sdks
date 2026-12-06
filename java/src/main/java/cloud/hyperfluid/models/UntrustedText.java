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
 * Every free-text field of a request, in one object: what a member wrote (the justification, an
 * approver's note, a rejection reason) is untrusted text. A client shows it as text, never as
 * markup, a link or an instruction, and nothing in it reaches an email or the audit log. The same
 * text still appears in the older top-level fields for one release.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UntrustedText {
    @JsonProperty("comments")
    private List<ApprovalCommentView> comments;

    @JsonProperty("justification")
    private String justification;

    @JsonProperty("rejection_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> rejectionReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UntrustedText() {}

    private UntrustedText(Builder builder) {
        this.comments = Utils.copyList(builder.comments);
        this.justification = builder.justification;
        this.rejectionReason = builder.rejectionReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UntrustedText}.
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
        builder.comments = Utils.mutableList(comments);
        builder.justification = justification;
        builder.rejectionReason = rejectionReason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code comments} property.
     *
     * @return the value, never null
     */
    public List<ApprovalCommentView> comments() {
        return Utils.required(comments, "comments");
    }

    /**
     * The {@code justification} property.
     *
     * @return the value, never null
     */
    public String justification() {
        return Utils.required(justification, "justification");
    }

    /**
     * The {@code rejection_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> rejectionReason() {
        return rejectionReason.asOptional();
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
        UntrustedText that = (UntrustedText) o;
        return Objects.equals(comments, that.comments)
                && Objects.equals(justification, that.justification)
                && Objects.equals(rejectionReason, that.rejectionReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(comments, justification, rejectionReason, additionalProperties);
    }

    @Override
    public String toString() {
        return "UntrustedText{"
                + "comments="
                + comments
                + ", justification="
                + justification
                + ", rejectionReason="
                + rejectionReason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UntrustedText}. */
    public static final class Builder {
        private List<ApprovalCommentView> comments;
        private String justification;
        private JsonField<String> rejectionReason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code comments} property.
         *
         * @param comments the value
         * @return this builder
         */
        public Builder comments(List<ApprovalCommentView> comments) {
            this.comments = Utils.mutableList(comments);
            return this;
        }

        /**
         * Adds an item to {@code comments}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCommentsItem(ApprovalCommentView item) {
            if (this.comments == null) {
                this.comments = new ArrayList<>();
            }
            this.comments.add(item);
            return this;
        }

        /**
         * The {@code justification} property.
         *
         * @param justification the value
         * @return this builder
         */
        public Builder justification(String justification) {
            this.justification = justification;
            return this;
        }

        /**
         * The {@code rejection_reason} property.
         *
         * @param rejectionReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rejectionReason(String rejectionReason) {
            this.rejectionReason = JsonField.ofNullable(rejectionReason);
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
         * The {@code UntrustedText}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UntrustedText build() {
            Utils.checkRequired(comments, "comments");
            Utils.checkRequired(justification, "justification");
            return new UntrustedText(this);
        }
    }

    /**
     * Parse {@code json} as {@code UntrustedText}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UntrustedText fromJson(String json) {
        return Utils.parse(json, UntrustedText.class);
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
