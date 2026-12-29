// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Totals of one window.
/// </summary>
public sealed partial record AiUsageTotals
{
    /// <summary>
    /// Organizations with at least one request in the window.
    /// </summary>
    [JsonPropertyName("active_organizations")]
    public required long ActiveOrganizations { get; init; }

    /// <summary>
    /// Prompt tokens the engines served from their prefix cache,
    /// from <c>llm_gateway_cached_prompt_tokens</c>. <c>null</c> when the window has no
    /// such series (no engine reported), never <c>0</c>; <c>null</c> on the hourly
    /// source. Billing does not read it.
    /// </summary>
    [JsonPropertyName("cached_input_tokens")]
    public long? CachedInputTokens { get; init; }

    /// <summary>
    /// The part of <c>error_count</c> the caller caused: a 4xx, a guardrail block
    /// included. <c>null</c> on the hourly source.
    /// </summary>
    [JsonPropertyName("client_error_count")]
    public long? ClientErrorCount { get; init; }

    /// <summary>
    /// Decisions answered on the public decision route.
    /// </summary>
    [JsonPropertyName("decisions")]
    public required long Decisions { get; init; }

    /// <summary>
    /// Requests that did not succeed: any <c>status</c> other than 2xx and
    /// <c>client_disconnect</c>. <c>null</c> on the hourly source, which keeps no status.
    /// </summary>
    [JsonPropertyName("error_count")]
    public long? ErrorCount { get; init; }

    /// <summary>The <c>input_tokens</c> property.</summary>
    [JsonPropertyName("input_tokens")]
    public required long InputTokens { get; init; }

    /// <summary>
    /// <c>null</c> on the hourly source.
    /// </summary>
    [JsonPropertyName("latency_p50_ms")]
    public double? LatencyP50Ms { get; init; }

    /// <summary>
    /// <c>null</c> on the hourly source.
    /// </summary>
    [JsonPropertyName("latency_p95_ms")]
    public double? LatencyP95Ms { get; init; }

    /// <summary>The <c>output_tokens</c> property.</summary>
    [JsonPropertyName("output_tokens")]
    public required long OutputTokens { get; init; }

    /// <summary>The <c>request_count</c> property.</summary>
    [JsonPropertyName("request_count")]
    public required long RequestCount { get; init; }

    /// <summary>
    /// The part of <c>error_count</c> the platform or the model caused: a 5xx, an
    /// upstream timeout or failure. <c>null</c> on the hourly source.
    /// </summary>
    [JsonPropertyName("server_error_count")]
    public long? ServerErrorCount { get; init; }

    /// <summary>The <c>total_tokens</c> property.</summary>
    [JsonPropertyName("total_tokens")]
    public required long TotalTokens { get; init; }

    /// <summary>
    /// Time to first token. <c>null</c> on the hourly source.
    /// </summary>
    [JsonPropertyName("ttft_p95_ms")]
    public double? TtftP95Ms { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiUsageTotals? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActiveOrganizations, other.ActiveOrganizations)
        && global::Hyperfluid.Equality.Equal(CachedInputTokens, other.CachedInputTokens)
        && global::Hyperfluid.Equality.Equal(ClientErrorCount, other.ClientErrorCount)
        && global::Hyperfluid.Equality.Equal(Decisions, other.Decisions)
        && global::Hyperfluid.Equality.Equal(ErrorCount, other.ErrorCount)
        && global::Hyperfluid.Equality.Equal(InputTokens, other.InputTokens)
        && global::Hyperfluid.Equality.Equal(LatencyP50Ms, other.LatencyP50Ms)
        && global::Hyperfluid.Equality.Equal(LatencyP95Ms, other.LatencyP95Ms)
        && global::Hyperfluid.Equality.Equal(OutputTokens, other.OutputTokens)
        && global::Hyperfluid.Equality.Equal(RequestCount, other.RequestCount)
        && global::Hyperfluid.Equality.Equal(ServerErrorCount, other.ServerErrorCount)
        && global::Hyperfluid.Equality.Equal(TotalTokens, other.TotalTokens)
        && global::Hyperfluid.Equality.Equal(TtftP95Ms, other.TtftP95Ms)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActiveOrganizations));
        hash.Add(global::Hyperfluid.Equality.Hash(CachedInputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientErrorCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Decisions));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorCount));
        hash.Add(global::Hyperfluid.Equality.Hash(InputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(LatencyP50Ms));
        hash.Add(global::Hyperfluid.Equality.Hash(LatencyP95Ms));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestCount));
        hash.Add(global::Hyperfluid.Equality.Hash(ServerErrorCount));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(TtftP95Ms));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
