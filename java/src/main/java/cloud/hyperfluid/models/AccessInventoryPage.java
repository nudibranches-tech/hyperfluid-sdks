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
 * One page of the inventory.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessInventoryPage {
    @JsonProperty("counts")
    private InventoryCounts counts;

    @JsonProperty("lines")
    private List<AccessLine> lines;

    @JsonProperty("next_cursor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> nextCursor = JsonField.missing();

    @JsonProperty("people")
    private Integer people;

    @JsonProperty("service_accounts")
    private Integer serviceAccounts;

    @JsonProperty("total")
    private Integer total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessInventoryPage() {}

    private AccessInventoryPage(Builder builder) {
        this.counts = builder.counts;
        this.lines = Utils.copyList(builder.lines);
        this.nextCursor = builder.nextCursor;
        this.people = builder.people;
        this.serviceAccounts = builder.serviceAccounts;
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessInventoryPage}.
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
        builder.counts = counts;
        builder.lines = Utils.mutableList(lines);
        builder.nextCursor = nextCursor;
        builder.people = people;
        builder.serviceAccounts = serviceAccounts;
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code counts} property.
     *
     * @return the value, never null
     */
    public InventoryCounts counts() {
        return Utils.required(counts, "counts");
    }

    /**
     * The {@code lines} property.
     *
     * @return the value, never null
     */
    public List<AccessLine> lines() {
        return Utils.required(lines, "lines");
    }

    /**
     * Pass it back as <code>cursor</code> for the next page; absent on the last.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return nextCursor.asOptional();
    }

    /**
     * Distinct people among those lines.
     *
     * @return the value, never null
     */
    public Integer people() {
        return Utils.required(people, "people");
    }

    /**
     * Distinct service accounts among those lines.
     *
     * @return the value, never null
     */
    public Integer serviceAccounts() {
        return Utils.required(serviceAccounts, "service_accounts");
    }

    /**
     * Lines that answer the filter, over every page.
     *
     * @return the value, never null
     */
    public Integer total() {
        return Utils.required(total, "total");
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
        AccessInventoryPage that = (AccessInventoryPage) o;
        return Objects.equals(counts, that.counts)
                && Objects.equals(lines, that.lines)
                && Objects.equals(nextCursor, that.nextCursor)
                && Objects.equals(people, that.people)
                && Objects.equals(serviceAccounts, that.serviceAccounts)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                counts, lines, nextCursor, people, serviceAccounts, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessInventoryPage{"
                + "counts="
                + counts
                + ", lines="
                + lines
                + ", nextCursor="
                + nextCursor
                + ", people="
                + people
                + ", serviceAccounts="
                + serviceAccounts
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessInventoryPage}. */
    public static final class Builder {
        private InventoryCounts counts;
        private List<AccessLine> lines;
        private JsonField<String> nextCursor = JsonField.missing();
        private Integer people;
        private Integer serviceAccounts;
        private Integer total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code counts} property.
         *
         * @param counts the value
         * @return this builder
         */
        public Builder counts(InventoryCounts counts) {
            this.counts = counts;
            return this;
        }

        /**
         * The {@code lines} property.
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(List<AccessLine> lines) {
            this.lines = Utils.mutableList(lines);
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(AccessLine item) {
            if (this.lines == null) {
                this.lines = new ArrayList<>();
            }
            this.lines.add(item);
            return this;
        }

        /**
         * Pass it back as <code>cursor</code> for the next page; absent on the last.
         *
         * @param nextCursor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextCursor(String nextCursor) {
            this.nextCursor = JsonField.ofNullable(nextCursor);
            return this;
        }

        /**
         * Distinct people among those lines.
         *
         * @param people the value
         * @return this builder
         */
        public Builder people(Integer people) {
            this.people = people;
            return this;
        }

        /**
         * Distinct service accounts among those lines.
         *
         * @param serviceAccounts the value
         * @return this builder
         */
        public Builder serviceAccounts(Integer serviceAccounts) {
            this.serviceAccounts = serviceAccounts;
            return this;
        }

        /**
         * Lines that answer the filter, over every page.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Integer total) {
            this.total = total;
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
         * The {@code AccessInventoryPage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessInventoryPage build() {
            Utils.checkRequired(counts, "counts");
            Utils.checkRequired(lines, "lines");
            Utils.checkRequired(people, "people");
            Utils.checkRequired(serviceAccounts, "service_accounts");
            Utils.checkRequired(total, "total");
            return new AccessInventoryPage(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessInventoryPage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessInventoryPage fromJson(String json) {
        return Utils.parse(json, AccessInventoryPage.class);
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
