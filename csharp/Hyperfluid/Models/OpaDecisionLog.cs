// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>OPADecisionLog</c> object.</summary>
public sealed partial record OpaDecisionLog
{
    /// <summary>The <c>bundles</c> property.</summary>
    [JsonPropertyName("bundles")]
    public IReadOnlyDictionary<string, JsonNode>? Bundles { get; init; }

    /// <summary>The <c>decision_id</c> property.</summary>
    [JsonPropertyName("decision_id")]
    public required string DecisionId { get; init; }

    /// <summary>The <c>delegated</c> property.</summary>
    [JsonPropertyName("delegated")]
    public IReadOnlyDictionary<string, JsonNode>? Delegated { get; init; }

    /// <summary>The <c>erased</c> property.</summary>
    [JsonPropertyName("erased")]
    public IReadOnlyList<string>? Erased { get; init; }

    /// <summary>The <c>gate</c> property.</summary>
    [JsonPropertyName("gate")]
    public IReadOnlyDictionary<string, JsonNode>? Gate { get; init; }

    /// <summary>The <c>gateway</c> property.</summary>
    [JsonPropertyName("gateway")]
    public IReadOnlyDictionary<string, JsonNode>? Gateway { get; init; }

    /// <summary>The <c>input</c> property.</summary>
    [JsonPropertyName("input")]
    public IReadOnlyDictionary<string, JsonNode>? Input { get; init; }

    /// <summary>The <c>labels</c> property.</summary>
    [JsonPropertyName("labels")]
    public required IReadOnlyDictionary<string, JsonNode> Labels { get; init; }

    /// <summary>The <c>masked</c> property.</summary>
    [JsonPropertyName("masked")]
    public IReadOnlyList<string>? Masked { get; init; }

    /// <summary>The <c>metrics</c> property.</summary>
    [JsonPropertyName("metrics")]
    public IReadOnlyDictionary<string, JsonNode>? Metrics { get; init; }

    /// <summary>The <c>nd_builtin_cache</c> property.</summary>
    [JsonPropertyName("nd_builtin_cache")]
    public bool? NdBuiltinCache { get; init; }

    /// <summary>The <c>path</c> property.</summary>
    [JsonPropertyName("path")]
    public required string Path { get; init; }

    /// <summary>The <c>query</c> property.</summary>
    [JsonPropertyName("query")]
    public string? Query { get; init; }

    /// <summary>The <c>req_id</c> property.</summary>
    [JsonPropertyName("req_id")]
    public long? ReqId { get; init; }

    /// <summary>The <c>request_context</c> property.</summary>
    [JsonPropertyName("request_context")]
    public IReadOnlyDictionary<string, JsonNode>? RequestContext { get; init; }

    /// <summary>The <c>requested_by</c> property.</summary>
    [JsonPropertyName("requested_by")]
    public required string RequestedBy { get; init; }

    /// <summary>The <c>result</c> property.</summary>
    [JsonPropertyName("result")]
    public IReadOnlyDictionary<string, JsonNode>? Result { get; init; }

    /// <summary>The <c>session_event</c> property.</summary>
    [JsonPropertyName("session_event")]
    public IReadOnlyDictionary<string, JsonNode>? SessionEvent { get; init; }

    /// <summary>The <c>span_id</c> property.</summary>
    [JsonPropertyName("span_id")]
    public string? SpanId { get; init; }

    /// <summary>The <c>timestamp</c> property.</summary>
    [JsonPropertyName("timestamp")]
    public required string Timestamp { get; init; }

    /// <summary>The <c>trace_id</c> property.</summary>
    [JsonPropertyName("trace_id")]
    public string? TraceId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OpaDecisionLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bundles, other.Bundles)
        && global::Hyperfluid.Equality.Equal(DecisionId, other.DecisionId)
        && global::Hyperfluid.Equality.Equal(Delegated, other.Delegated)
        && global::Hyperfluid.Equality.Equal(Erased, other.Erased)
        && global::Hyperfluid.Equality.Equal(Gate, other.Gate)
        && global::Hyperfluid.Equality.Equal(Gateway, other.Gateway)
        && global::Hyperfluid.Equality.Equal(Input, other.Input)
        && global::Hyperfluid.Equality.Equal(Labels, other.Labels)
        && global::Hyperfluid.Equality.Equal(Masked, other.Masked)
        && global::Hyperfluid.Equality.Equal(Metrics, other.Metrics)
        && global::Hyperfluid.Equality.Equal(NdBuiltinCache, other.NdBuiltinCache)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Query, other.Query)
        && global::Hyperfluid.Equality.Equal(ReqId, other.ReqId)
        && global::Hyperfluid.Equality.Equal(RequestContext, other.RequestContext)
        && global::Hyperfluid.Equality.Equal(RequestedBy, other.RequestedBy)
        && global::Hyperfluid.Equality.Equal(Result, other.Result)
        && global::Hyperfluid.Equality.Equal(SessionEvent, other.SessionEvent)
        && global::Hyperfluid.Equality.Equal(SpanId, other.SpanId)
        && global::Hyperfluid.Equality.Equal(Timestamp, other.Timestamp)
        && global::Hyperfluid.Equality.Equal(TraceId, other.TraceId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bundles));
        hash.Add(global::Hyperfluid.Equality.Hash(DecisionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Delegated));
        hash.Add(global::Hyperfluid.Equality.Hash(Erased));
        hash.Add(global::Hyperfluid.Equality.Hash(Gate));
        hash.Add(global::Hyperfluid.Equality.Hash(Gateway));
        hash.Add(global::Hyperfluid.Equality.Hash(Input));
        hash.Add(global::Hyperfluid.Equality.Hash(Labels));
        hash.Add(global::Hyperfluid.Equality.Hash(Masked));
        hash.Add(global::Hyperfluid.Equality.Hash(Metrics));
        hash.Add(global::Hyperfluid.Equality.Hash(NdBuiltinCache));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Query));
        hash.Add(global::Hyperfluid.Equality.Hash(ReqId));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestContext));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Result));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionEvent));
        hash.Add(global::Hyperfluid.Equality.Hash(SpanId));
        hash.Add(global::Hyperfluid.Equality.Hash(Timestamp));
        hash.Add(global::Hyperfluid.Equality.Hash(TraceId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
