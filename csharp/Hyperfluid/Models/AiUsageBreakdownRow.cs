// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AiUsageBreakdownRow</c> object.</summary>
public sealed partial record AiUsageBreakdownRow
{
    /// <summary>
    /// Prompt tokens served from cache. <c>null</c> when nothing
    /// reported in the window, and on the hourly source.
    /// </summary>
    [JsonPropertyName("cached_input_tokens")]
    public long? CachedInputTokens { get; init; }

    /// <summary>
    /// 4xx answers, guardrail blocks included. <c>null</c> on the hourly source.
    /// </summary>
    [JsonPropertyName("client_error_count")]
    public long? ClientErrorCount { get; init; }

    /// <summary>The <c>decisions</c> property.</summary>
    [JsonPropertyName("decisions")]
    public required long Decisions { get; init; }

    /// <summary>
    /// <c>null</c> on the hourly source.
    /// </summary>
    [JsonPropertyName("error_count")]
    public long? ErrorCount { get; init; }

    /// <summary>The <c>input_tokens</c> property.</summary>
    [JsonPropertyName("input_tokens")]
    public required long InputTokens { get; init; }

    /// <summary>The <c>key</c> property.</summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public AiUsageModelKind? Kind { get; init; }

    /// <summary>The <c>label</c> property.</summary>
    [JsonPropertyName("label")]
    public required string Label { get; init; }

    /// <summary>
    /// <c>null</c> on the hourly source.
    /// </summary>
    [JsonPropertyName("latency_p95_ms")]
    public double? LatencyP95Ms { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public Guid? OrganizationId { get; init; }

    /// <summary>The <c>organization_name</c> property.</summary>
    [JsonPropertyName("organization_name")]
    public string? OrganizationName { get; init; }

    /// <summary>The <c>output_tokens</c> property.</summary>
    [JsonPropertyName("output_tokens")]
    public required long OutputTokens { get; init; }

    /// <summary>The <c>principal_id</c> property.</summary>
    [JsonPropertyName("principal_id")]
    public string? PrincipalId { get; init; }

    /// <summary>The <c>principal_type</c> property.</summary>
    [JsonPropertyName("principal_type")]
    public AiUsagePrincipalType? PrincipalType { get; init; }

    /// <summary>The <c>request_count</c> property.</summary>
    [JsonPropertyName("request_count")]
    public required long RequestCount { get; init; }

    /// <summary>
    /// 5xx answers and upstream failures. <c>null</c> on the hourly source.
    /// </summary>
    [JsonPropertyName("server_error_count")]
    public long? ServerErrorCount { get; init; }

    /// <summary>
    /// Organization slug, or the key prefix of an API key.
    /// </summary>
    [JsonPropertyName("sublabel")]
    public string? Sublabel { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiUsageBreakdownRow? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CachedInputTokens, other.CachedInputTokens)
        && global::Hyperfluid.Equality.Equal(ClientErrorCount, other.ClientErrorCount)
        && global::Hyperfluid.Equality.Equal(Decisions, other.Decisions)
        && global::Hyperfluid.Equality.Equal(ErrorCount, other.ErrorCount)
        && global::Hyperfluid.Equality.Equal(InputTokens, other.InputTokens)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Label, other.Label)
        && global::Hyperfluid.Equality.Equal(LatencyP95Ms, other.LatencyP95Ms)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OrganizationName, other.OrganizationName)
        && global::Hyperfluid.Equality.Equal(OutputTokens, other.OutputTokens)
        && global::Hyperfluid.Equality.Equal(PrincipalId, other.PrincipalId)
        && global::Hyperfluid.Equality.Equal(PrincipalType, other.PrincipalType)
        && global::Hyperfluid.Equality.Equal(RequestCount, other.RequestCount)
        && global::Hyperfluid.Equality.Equal(ServerErrorCount, other.ServerErrorCount)
        && global::Hyperfluid.Equality.Equal(Sublabel, other.Sublabel)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CachedInputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientErrorCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Decisions));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorCount));
        hash.Add(global::Hyperfluid.Equality.Hash(InputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Label));
        hash.Add(global::Hyperfluid.Equality.Hash(LatencyP95Ms));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationName));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalId));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalType));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestCount));
        hash.Add(global::Hyperfluid.Equality.Hash(ServerErrorCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Sublabel));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
