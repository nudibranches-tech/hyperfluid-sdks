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
public final class OpaDecisionLog {
    @JsonProperty("bundles")
    private Map<String, Object> bundles;

    @JsonProperty("decision_id")
    private String decisionId;

    @JsonProperty("delegated")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> delegated = JsonField.missing();

    @JsonProperty("erased")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> erased = JsonField.missing();

    @JsonProperty("gate")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> gate = JsonField.missing();

    @JsonProperty("gateway")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> gateway = JsonField.missing();

    @JsonProperty("input")
    private Map<String, Object> input;

    @JsonProperty("labels")
    private Map<String, Object> labels;

    @JsonProperty("masked")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> masked = JsonField.missing();

    @JsonProperty("metrics")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> metrics = JsonField.missing();

    @JsonProperty("nd_builtin_cache")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> ndBuiltinCache = JsonField.missing();

    @JsonProperty("path")
    private String path;

    @JsonProperty("query")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> query = JsonField.missing();

    @JsonProperty("req_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> reqId = JsonField.missing();

    @JsonProperty("request_context")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> requestContext = JsonField.missing();

    @JsonProperty("requested_by")
    private String requestedBy;

    @JsonProperty("result")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> result = JsonField.missing();

    @JsonProperty("session_event")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> sessionEvent = JsonField.missing();

    @JsonProperty("span_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> spanId = JsonField.missing();

    @JsonProperty("timestamp")
    private String timestamp;

    @JsonProperty("trace_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> traceId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OpaDecisionLog() {}

    private OpaDecisionLog(Builder builder) {
        this.bundles = Utils.copyMap(builder.bundles);
        this.decisionId = builder.decisionId;
        this.delegated = builder.delegated.map(Utils::copyMap);
        this.erased = builder.erased.map(Utils::copyList);
        this.gate = builder.gate.map(Utils::copyMap);
        this.gateway = builder.gateway.map(Utils::copyMap);
        this.input = Utils.copyMap(builder.input);
        this.labels = Utils.copyMap(builder.labels);
        this.masked = builder.masked.map(Utils::copyList);
        this.metrics = builder.metrics.map(Utils::copyMap);
        this.ndBuiltinCache = builder.ndBuiltinCache;
        this.path = builder.path;
        this.query = builder.query;
        this.reqId = builder.reqId;
        this.requestContext = builder.requestContext.map(Utils::copyMap);
        this.requestedBy = builder.requestedBy;
        this.result = builder.result.map(Utils::copyMap);
        this.sessionEvent = builder.sessionEvent.map(Utils::copyMap);
        this.spanId = builder.spanId;
        this.timestamp = builder.timestamp;
        this.traceId = builder.traceId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OpaDecisionLog}.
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
        builder.bundles = Utils.mutableMap(bundles);
        builder.decisionId = decisionId;
        builder.delegated = delegated.map(Utils::mutableMap);
        builder.erased = erased.map(Utils::mutableList);
        builder.gate = gate.map(Utils::mutableMap);
        builder.gateway = gateway.map(Utils::mutableMap);
        builder.input = Utils.mutableMap(input);
        builder.labels = Utils.mutableMap(labels);
        builder.masked = masked.map(Utils::mutableList);
        builder.metrics = metrics.map(Utils::mutableMap);
        builder.ndBuiltinCache = ndBuiltinCache;
        builder.path = path;
        builder.query = query;
        builder.reqId = reqId;
        builder.requestContext = requestContext.map(Utils::mutableMap);
        builder.requestedBy = requestedBy;
        builder.result = result.map(Utils::mutableMap);
        builder.sessionEvent = sessionEvent.map(Utils::mutableMap);
        builder.spanId = spanId;
        builder.timestamp = timestamp;
        builder.traceId = traceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bundles} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Object>> bundles() {
        return Optional.ofNullable(bundles);
    }

    /**
     * The {@code decision_id} property.
     *
     * @return the value, never null
     */
    public String decisionId() {
        return Utils.required(decisionId, "decision_id");
    }

    /**
     * The {@code delegated} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> delegated() {
        return delegated.asOptional();
    }

    /**
     * The {@code erased} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> erased() {
        return erased.asOptional();
    }

    /**
     * The {@code gate} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> gate() {
        return gate.asOptional();
    }

    /**
     * The {@code gateway} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> gateway() {
        return gateway.asOptional();
    }

    /**
     * The {@code input} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Object>> input() {
        return Optional.ofNullable(input);
    }

    /**
     * The {@code labels} property.
     *
     * @return the value, never null
     */
    public Map<String, Object> labels() {
        return Utils.required(labels, "labels");
    }

    /**
     * The {@code masked} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> masked() {
        return masked.asOptional();
    }

    /**
     * The {@code metrics} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> metrics() {
        return metrics.asOptional();
    }

    /**
     * The {@code nd_builtin_cache} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> ndBuiltinCache() {
        return ndBuiltinCache.asOptional();
    }

    /**
     * The {@code path} property.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
    }

    /**
     * The {@code query} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> query() {
        return query.asOptional();
    }

    /**
     * The {@code req_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> reqId() {
        return reqId.asOptional();
    }

    /**
     * The {@code request_context} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> requestContext() {
        return requestContext.asOptional();
    }

    /**
     * The {@code requested_by} property.
     *
     * @return the value, never null
     */
    public String requestedBy() {
        return Utils.required(requestedBy, "requested_by");
    }

    /**
     * The {@code result} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> result() {
        return result.asOptional();
    }

    /**
     * The {@code session_event} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> sessionEvent() {
        return sessionEvent.asOptional();
    }

    /**
     * The {@code span_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> spanId() {
        return spanId.asOptional();
    }

    /**
     * The {@code timestamp} property.
     *
     * @return the value, never null
     */
    public String timestamp() {
        return Utils.required(timestamp, "timestamp");
    }

    /**
     * The {@code trace_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> traceId() {
        return traceId.asOptional();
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
        OpaDecisionLog that = (OpaDecisionLog) o;
        return Objects.equals(bundles, that.bundles)
                && Objects.equals(decisionId, that.decisionId)
                && Objects.equals(delegated, that.delegated)
                && Objects.equals(erased, that.erased)
                && Objects.equals(gate, that.gate)
                && Objects.equals(gateway, that.gateway)
                && Objects.equals(input, that.input)
                && Objects.equals(labels, that.labels)
                && Objects.equals(masked, that.masked)
                && Objects.equals(metrics, that.metrics)
                && Objects.equals(ndBuiltinCache, that.ndBuiltinCache)
                && Objects.equals(path, that.path)
                && Objects.equals(query, that.query)
                && Objects.equals(reqId, that.reqId)
                && Objects.equals(requestContext, that.requestContext)
                && Objects.equals(requestedBy, that.requestedBy)
                && Objects.equals(result, that.result)
                && Objects.equals(sessionEvent, that.sessionEvent)
                && Objects.equals(spanId, that.spanId)
                && Objects.equals(timestamp, that.timestamp)
                && Objects.equals(traceId, that.traceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bundles,
                decisionId,
                delegated,
                erased,
                gate,
                gateway,
                input,
                labels,
                masked,
                metrics,
                ndBuiltinCache,
                path,
                query,
                reqId,
                requestContext,
                requestedBy,
                result,
                sessionEvent,
                spanId,
                timestamp,
                traceId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OpaDecisionLog{"
                + "bundles="
                + bundles
                + ", decisionId="
                + decisionId
                + ", delegated="
                + delegated
                + ", erased="
                + erased
                + ", gate="
                + gate
                + ", gateway="
                + gateway
                + ", input="
                + input
                + ", labels="
                + labels
                + ", masked="
                + masked
                + ", metrics="
                + metrics
                + ", ndBuiltinCache="
                + ndBuiltinCache
                + ", path="
                + path
                + ", query="
                + query
                + ", reqId="
                + reqId
                + ", requestContext="
                + requestContext
                + ", requestedBy="
                + requestedBy
                + ", result="
                + result
                + ", sessionEvent="
                + sessionEvent
                + ", spanId="
                + spanId
                + ", timestamp="
                + timestamp
                + ", traceId="
                + traceId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OpaDecisionLog}. */
    public static final class Builder {
        private Map<String, Object> bundles;
        private String decisionId;
        private JsonField<Map<String, Object>> delegated = JsonField.missing();
        private JsonField<List<String>> erased = JsonField.missing();
        private JsonField<Map<String, Object>> gate = JsonField.missing();
        private JsonField<Map<String, Object>> gateway = JsonField.missing();
        private Map<String, Object> input;
        private Map<String, Object> labels;
        private JsonField<List<String>> masked = JsonField.missing();
        private JsonField<Map<String, Object>> metrics = JsonField.missing();
        private JsonField<Boolean> ndBuiltinCache = JsonField.missing();
        private String path;
        private JsonField<String> query = JsonField.missing();
        private JsonField<Long> reqId = JsonField.missing();
        private JsonField<Map<String, Object>> requestContext = JsonField.missing();
        private String requestedBy;
        private JsonField<Map<String, Object>> result = JsonField.missing();
        private JsonField<Map<String, Object>> sessionEvent = JsonField.missing();
        private JsonField<String> spanId = JsonField.missing();
        private String timestamp;
        private JsonField<String> traceId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bundles} property.
         *
         * @param bundles the value
         * @return this builder
         */
        public Builder bundles(Map<String, Object> bundles) {
            this.bundles = Utils.mutableMap(bundles);
            return this;
        }

        /**
         * Puts an entry in {@code bundles}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putBundlesItem(String key, Object item) {
            if (this.bundles == null) {
                this.bundles = new LinkedHashMap<>();
            }
            this.bundles.put(key, item);
            return this;
        }

        /**
         * The {@code decision_id} property.
         *
         * @param decisionId the value
         * @return this builder
         */
        public Builder decisionId(String decisionId) {
            this.decisionId = decisionId;
            return this;
        }

        /**
         * The {@code delegated} property.
         *
         * @param delegated the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder delegated(Map<String, Object> delegated) {
            this.delegated = JsonField.ofNullable(Utils.mutableMap(delegated));
            return this;
        }

        /**
         * Puts an entry in {@code delegated}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putDelegatedItem(String key, Object item) {
            Map<String, Object> items = this.delegated.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.delegated = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The {@code erased} property.
         *
         * @param erased the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder erased(List<String> erased) {
            this.erased = JsonField.ofNullable(Utils.mutableList(erased));
            return this;
        }

        /**
         * Adds an item to {@code erased}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addErasedItem(String item) {
            List<String> items = this.erased.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.erased = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code gate} property.
         *
         * @param gate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder gate(Map<String, Object> gate) {
            this.gate = JsonField.ofNullable(Utils.mutableMap(gate));
            return this;
        }

        /**
         * Puts an entry in {@code gate}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putGateItem(String key, Object item) {
            Map<String, Object> items = this.gate.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.gate = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The {@code gateway} property.
         *
         * @param gateway the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder gateway(Map<String, Object> gateway) {
            this.gateway = JsonField.ofNullable(Utils.mutableMap(gateway));
            return this;
        }

        /**
         * Puts an entry in {@code gateway}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putGatewayItem(String key, Object item) {
            Map<String, Object> items = this.gateway.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.gateway = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The {@code input} property.
         *
         * @param input the value
         * @return this builder
         */
        public Builder input(Map<String, Object> input) {
            this.input = Utils.mutableMap(input);
            return this;
        }

        /**
         * Puts an entry in {@code input}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putInputItem(String key, Object item) {
            if (this.input == null) {
                this.input = new LinkedHashMap<>();
            }
            this.input.put(key, item);
            return this;
        }

        /**
         * The {@code labels} property.
         *
         * @param labels the value
         * @return this builder
         */
        public Builder labels(Map<String, Object> labels) {
            this.labels = Utils.mutableMap(labels);
            return this;
        }

        /**
         * Puts an entry in {@code labels}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putLabelsItem(String key, Object item) {
            if (this.labels == null) {
                this.labels = new LinkedHashMap<>();
            }
            this.labels.put(key, item);
            return this;
        }

        /**
         * The {@code masked} property.
         *
         * @param masked the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder masked(List<String> masked) {
            this.masked = JsonField.ofNullable(Utils.mutableList(masked));
            return this;
        }

        /**
         * Adds an item to {@code masked}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMaskedItem(String item) {
            List<String> items = this.masked.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.masked = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code metrics} property.
         *
         * @param metrics the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder metrics(Map<String, Object> metrics) {
            this.metrics = JsonField.ofNullable(Utils.mutableMap(metrics));
            return this;
        }

        /**
         * Puts an entry in {@code metrics}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putMetricsItem(String key, Object item) {
            Map<String, Object> items = this.metrics.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.metrics = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The {@code nd_builtin_cache} property.
         *
         * @param ndBuiltinCache the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ndBuiltinCache(Boolean ndBuiltinCache) {
            this.ndBuiltinCache = JsonField.ofNullable(ndBuiltinCache);
            return this;
        }

        /**
         * The {@code path} property.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * The {@code query} property.
         *
         * @param query the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder query(String query) {
            this.query = JsonField.ofNullable(query);
            return this;
        }

        /**
         * The {@code req_id} property.
         *
         * @param reqId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reqId(Long reqId) {
            this.reqId = JsonField.ofNullable(reqId);
            return this;
        }

        /**
         * The {@code request_context} property.
         *
         * @param requestContext the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requestContext(Map<String, Object> requestContext) {
            this.requestContext = JsonField.ofNullable(Utils.mutableMap(requestContext));
            return this;
        }

        /**
         * Puts an entry in {@code request_context}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putRequestContextItem(String key, Object item) {
            Map<String, Object> items = this.requestContext.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.requestContext = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The {@code requested_by} property.
         *
         * @param requestedBy the value
         * @return this builder
         */
        public Builder requestedBy(String requestedBy) {
            this.requestedBy = requestedBy;
            return this;
        }

        /**
         * The {@code result} property.
         *
         * @param result the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder result(Map<String, Object> result) {
            this.result = JsonField.ofNullable(Utils.mutableMap(result));
            return this;
        }

        /**
         * Puts an entry in {@code result}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putResultItem(String key, Object item) {
            Map<String, Object> items = this.result.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.result = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The {@code session_event} property.
         *
         * @param sessionEvent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sessionEvent(Map<String, Object> sessionEvent) {
            this.sessionEvent = JsonField.ofNullable(Utils.mutableMap(sessionEvent));
            return this;
        }

        /**
         * Puts an entry in {@code session_event}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putSessionEventItem(String key, Object item) {
            Map<String, Object> items = this.sessionEvent.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.sessionEvent = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The {@code span_id} property.
         *
         * @param spanId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder spanId(String spanId) {
            this.spanId = JsonField.ofNullable(spanId);
            return this;
        }

        /**
         * The {@code timestamp} property.
         *
         * @param timestamp the value
         * @return this builder
         */
        public Builder timestamp(String timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        /**
         * The {@code trace_id} property.
         *
         * @param traceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder traceId(String traceId) {
            this.traceId = JsonField.ofNullable(traceId);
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
         * The {@code OpaDecisionLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OpaDecisionLog build() {
            Utils.checkRequired(decisionId, "decision_id");
            Utils.checkRequired(labels, "labels");
            Utils.checkRequired(path, "path");
            Utils.checkRequired(requestedBy, "requested_by");
            Utils.checkRequired(timestamp, "timestamp");
            return new OpaDecisionLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code OpaDecisionLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OpaDecisionLog fromJson(String json) {
        return Utils.parse(json, OpaDecisionLog.class);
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
