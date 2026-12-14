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

/**
 * One proposal of a describe Change, as stored and as shown.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DescribeRow {
    @JsonProperty("area")
    private DescribeArea area;

    @JsonProperty("by_ai")
    private Boolean byAi;

    @JsonProperty("detail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> detail = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("issue")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> issue = JsonField.missing();

    @JsonProperty("origin")
    private DescribeOrigin origin;

    @JsonProperty("page")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> page = JsonField.missing();

    @JsonProperty("proposal")
    private DescribeProposal proposal;

    @JsonProperty("render")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PageRender> render = JsonField.missing();

    @JsonProperty("status")
    private RowStatus status;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DescribeRow() {}

    private DescribeRow(Builder builder) {
        this.area = builder.area;
        this.byAi = builder.byAi;
        this.detail = builder.detail;
        this.id = builder.id;
        this.issue = builder.issue;
        this.origin = builder.origin;
        this.page = builder.page;
        this.proposal = builder.proposal;
        this.render = builder.render;
        this.status = builder.status;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DescribeRow}.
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
        builder.area = area;
        builder.byAi = byAi;
        builder.detail = detail;
        builder.id = id;
        builder.issue = issue;
        builder.origin = origin;
        builder.page = page;
        builder.proposal = proposal;
        builder.render = render;
        builder.status = status;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code area} property.
     *
     * @return the value, never null
     */
    public DescribeArea area() {
        return Utils.required(area, "area");
    }

    /**
     * The Assistant wrote it (or named it, for a crawled page).
     *
     * @return the value, never null
     */
    public Boolean byAi() {
        return Utils.required(byAi, "by_ai");
    }

    /**
     * "6 fields", "web · :8000".
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> detail() {
        return detail.asOptional();
    }

    /**
     * <code>d1</code>, <code>d2</code>… in the order they were proposed.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Why it cannot be kept as it is (it does not apply to the branch).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> issue() {
        return issue.asOptional();
    }

    /**
     * The {@code origin} property.
     *
     * @return the value, never null
     */
    public DescribeOrigin origin() {
        return Utils.required(origin, "origin");
    }

    /**
     * The page template a crawl found (<code>/batches/{id}</code>): what the Assistant names.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> page() {
        return page.asOptional();
    }

    /**
     * The {@code proposal} property.
     *
     * @return the value, never null
     */
    public DescribeProposal proposal() {
        return Utils.required(proposal, "proposal");
    }

    /**
     * The {@code render} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PageRender> render() {
        return render.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public RowStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * "Part app", "Entity batch", "QC lead", "/batches".
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
        DescribeRow that = (DescribeRow) o;
        return Objects.equals(area, that.area)
                && Objects.equals(byAi, that.byAi)
                && Objects.equals(detail, that.detail)
                && Objects.equals(id, that.id)
                && Objects.equals(issue, that.issue)
                && Objects.equals(origin, that.origin)
                && Objects.equals(page, that.page)
                && Objects.equals(proposal, that.proposal)
                && Objects.equals(render, that.render)
                && Objects.equals(status, that.status)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                area,
                byAi,
                detail,
                id,
                issue,
                origin,
                page,
                proposal,
                render,
                status,
                title,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DescribeRow{"
                + "area="
                + area
                + ", byAi="
                + byAi
                + ", detail="
                + detail
                + ", id="
                + id
                + ", issue="
                + issue
                + ", origin="
                + origin
                + ", page="
                + page
                + ", proposal="
                + proposal
                + ", render="
                + render
                + ", status="
                + status
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DescribeRow}. */
    public static final class Builder {
        private DescribeArea area;
        private Boolean byAi;
        private JsonField<String> detail = JsonField.missing();
        private String id;
        private JsonField<String> issue = JsonField.missing();
        private DescribeOrigin origin;
        private JsonField<String> page = JsonField.missing();
        private DescribeProposal proposal;
        private JsonField<PageRender> render = JsonField.missing();
        private RowStatus status;
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code area} property.
         *
         * @param area the value
         * @return this builder
         */
        public Builder area(DescribeArea area) {
            this.area = area;
            return this;
        }

        /**
         * The Assistant wrote it (or named it, for a crawled page).
         *
         * @param byAi the value
         * @return this builder
         */
        public Builder byAi(Boolean byAi) {
            this.byAi = byAi;
            return this;
        }

        /**
         * "6 fields", "web · :8000".
         *
         * @param detail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder detail(String detail) {
            this.detail = JsonField.ofNullable(detail);
            return this;
        }

        /**
         * <code>d1</code>, <code>d2</code>… in the order they were proposed.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Why it cannot be kept as it is (it does not apply to the branch).
         *
         * @param issue the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder issue(String issue) {
            this.issue = JsonField.ofNullable(issue);
            return this;
        }

        /**
         * The {@code origin} property.
         *
         * @param origin the value
         * @return this builder
         */
        public Builder origin(DescribeOrigin origin) {
            this.origin = origin;
            return this;
        }

        /**
         * The page template a crawl found (<code>/batches/{id}</code>): what the Assistant names.
         *
         * @param page the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder page(String page) {
            this.page = JsonField.ofNullable(page);
            return this;
        }

        /**
         * The {@code proposal} property.
         *
         * @param proposal the value
         * @return this builder
         */
        public Builder proposal(DescribeProposal proposal) {
            this.proposal = proposal;
            return this;
        }

        /**
         * The {@code render} property.
         *
         * @param render the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder render(PageRender render) {
            this.render = JsonField.ofNullable(render);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(RowStatus status) {
            this.status = status;
            return this;
        }

        /**
         * "Part app", "Entity batch", "QC lead", "/batches".
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code DescribeRow}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DescribeRow build() {
            Utils.checkRequired(area, "area");
            Utils.checkRequired(byAi, "by_ai");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(origin, "origin");
            Utils.checkRequired(proposal, "proposal");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(title, "title");
            return new DescribeRow(this);
        }
    }

    /**
     * Parse {@code json} as {@code DescribeRow}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DescribeRow fromJson(String json) {
        return Utils.parse(json, DescribeRow.class);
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
