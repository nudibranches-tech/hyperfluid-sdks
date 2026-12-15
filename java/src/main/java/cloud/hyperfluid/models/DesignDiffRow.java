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
 * One row of Change › Design.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DesignDiffRow {
    @JsonProperty("after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DesignRender> after = JsonField.missing();

    @JsonProperty("before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DesignRender> before = JsonField.missing();

    @JsonProperty("changed")
    private Boolean changed;

    @JsonProperty("findings_fixed")
    private List<RenderFinding> findingsFixed;

    @JsonProperty("findings_new")
    private List<RenderFinding> findingsNew;

    @JsonProperty("screen_id")
    private String screenId;

    @JsonProperty("screen_key")
    private String screenKey;

    @JsonProperty("state")
    private String state;

    @JsonProperty("status")
    private DiffStatus status;

    @JsonProperty("width")
    private Integer width;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DesignDiffRow() {}

    private DesignDiffRow(Builder builder) {
        this.after = builder.after;
        this.before = builder.before;
        this.changed = builder.changed;
        this.findingsFixed = Utils.copyList(builder.findingsFixed);
        this.findingsNew = Utils.copyList(builder.findingsNew);
        this.screenId = builder.screenId;
        this.screenKey = builder.screenKey;
        this.state = builder.state;
        this.status = builder.status;
        this.width = builder.width;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DesignDiffRow}.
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
        builder.after = after;
        builder.before = before;
        builder.changed = changed;
        builder.findingsFixed = Utils.mutableList(findingsFixed);
        builder.findingsNew = Utils.mutableList(findingsNew);
        builder.screenId = screenId;
        builder.screenKey = screenKey;
        builder.state = state;
        builder.status = status;
        builder.width = width;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code after} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DesignRender> after() {
        return after.asOptional();
    }

    /**
     * The {@code before} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DesignRender> before() {
        return before.asOptional();
    }

    /**
     * The {@code changed} property.
     *
     * @return the value, never null
     */
    public Boolean changed() {
        return Utils.required(changed, "changed");
    }

    /**
     * The {@code findings_fixed} property.
     *
     * @return the value, never null
     */
    public List<RenderFinding> findingsFixed() {
        return Utils.required(findingsFixed, "findings_fixed");
    }

    /**
     * The {@code findings_new} property.
     *
     * @return the value, never null
     */
    public List<RenderFinding> findingsNew() {
        return Utils.required(findingsNew, "findings_new");
    }

    /**
     * The {@code screen_id} property.
     *
     * @return the value, never null
     */
    public String screenId() {
        return Utils.required(screenId, "screen_id");
    }

    /**
     * The {@code screen_key} property.
     *
     * @return the value, never null
     */
    public String screenKey() {
        return Utils.required(screenKey, "screen_key");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public String state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public DiffStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code width} property.
     *
     * @return the value, never null
     */
    public Integer width() {
        return Utils.required(width, "width");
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
        DesignDiffRow that = (DesignDiffRow) o;
        return Objects.equals(after, that.after)
                && Objects.equals(before, that.before)
                && Objects.equals(changed, that.changed)
                && Objects.equals(findingsFixed, that.findingsFixed)
                && Objects.equals(findingsNew, that.findingsNew)
                && Objects.equals(screenId, that.screenId)
                && Objects.equals(screenKey, that.screenKey)
                && Objects.equals(state, that.state)
                && Objects.equals(status, that.status)
                && Objects.equals(width, that.width)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                after,
                before,
                changed,
                findingsFixed,
                findingsNew,
                screenId,
                screenKey,
                state,
                status,
                width,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DesignDiffRow{"
                + "after="
                + after
                + ", before="
                + before
                + ", changed="
                + changed
                + ", findingsFixed="
                + findingsFixed
                + ", findingsNew="
                + findingsNew
                + ", screenId="
                + screenId
                + ", screenKey="
                + screenKey
                + ", state="
                + state
                + ", status="
                + status
                + ", width="
                + width
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DesignDiffRow}. */
    public static final class Builder {
        private JsonField<DesignRender> after = JsonField.missing();
        private JsonField<DesignRender> before = JsonField.missing();
        private Boolean changed;
        private List<RenderFinding> findingsFixed;
        private List<RenderFinding> findingsNew;
        private String screenId;
        private String screenKey;
        private String state;
        private DiffStatus status;
        private Integer width;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code after} property.
         *
         * @param after the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder after(DesignRender after) {
            this.after = JsonField.ofNullable(after);
            return this;
        }

        /**
         * The {@code before} property.
         *
         * @param before the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder before(DesignRender before) {
            this.before = JsonField.ofNullable(before);
            return this;
        }

        /**
         * The {@code changed} property.
         *
         * @param changed the value
         * @return this builder
         */
        public Builder changed(Boolean changed) {
            this.changed = changed;
            return this;
        }

        /**
         * The {@code findings_fixed} property.
         *
         * @param findingsFixed the value
         * @return this builder
         */
        public Builder findingsFixed(List<RenderFinding> findingsFixed) {
            this.findingsFixed = Utils.mutableList(findingsFixed);
            return this;
        }

        /**
         * Adds an item to {@code findings_fixed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFindingsFixedItem(RenderFinding item) {
            if (this.findingsFixed == null) {
                this.findingsFixed = new ArrayList<>();
            }
            this.findingsFixed.add(item);
            return this;
        }

        /**
         * The {@code findings_new} property.
         *
         * @param findingsNew the value
         * @return this builder
         */
        public Builder findingsNew(List<RenderFinding> findingsNew) {
            this.findingsNew = Utils.mutableList(findingsNew);
            return this;
        }

        /**
         * Adds an item to {@code findings_new}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFindingsNewItem(RenderFinding item) {
            if (this.findingsNew == null) {
                this.findingsNew = new ArrayList<>();
            }
            this.findingsNew.add(item);
            return this;
        }

        /**
         * The {@code screen_id} property.
         *
         * @param screenId the value
         * @return this builder
         */
        public Builder screenId(String screenId) {
            this.screenId = screenId;
            return this;
        }

        /**
         * The {@code screen_key} property.
         *
         * @param screenKey the value
         * @return this builder
         */
        public Builder screenKey(String screenKey) {
            this.screenKey = screenKey;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(DiffStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code width} property.
         *
         * @param width the value
         * @return this builder
         */
        public Builder width(Integer width) {
            this.width = width;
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
         * The {@code DesignDiffRow}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DesignDiffRow build() {
            Utils.checkRequired(changed, "changed");
            Utils.checkRequired(findingsFixed, "findings_fixed");
            Utils.checkRequired(findingsNew, "findings_new");
            Utils.checkRequired(screenId, "screen_id");
            Utils.checkRequired(screenKey, "screen_key");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(width, "width");
            return new DesignDiffRow(this);
        }
    }

    /**
     * Parse {@code json} as {@code DesignDiffRow}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DesignDiffRow fromJson(String json) {
        return Utils.parse(json, DesignDiffRow.class);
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
