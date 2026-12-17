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
/// The settings of an existing pipeline, rebuilt from its stored definition
/// for an edit form. Credentials come back as secret references only: a key
/// stored inline is never returned, its field is listed in
/// <c>literal_credentials</c> instead and an edit that leaves it blank keeps it.
/// </summary>
public sealed partial record PipelineEditableConfig
{
    /// <summary>The <c>config</c> property.</summary>
    [JsonPropertyName("config")]
    public required UpdatePipelineConfigRequest Config { get; init; }

    /// <summary>The <c>limit</c> property.</summary>
    [JsonPropertyName("limit")]
    public PipelineEditLimit? Limit { get; init; }

    /// <summary>
    /// Dotted paths of the credentials stored inline, e.g.
    /// <c>classification.api_key</c>.
    /// </summary>
    [JsonPropertyName("literal_credentials")]
    public required IReadOnlyList<string> LiteralCredentials { get; init; }

    /// <summary>The <c>max_duration_minutes</c> property.</summary>
    [JsonPropertyName("max_duration_minutes")]
    public int? MaxDurationMinutes { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>pipeline_id</c> property.</summary>
    [JsonPropertyName("pipeline_id")]
    public required Guid PipelineId { get; init; }

    /// <summary>The <c>pipeline_type</c> property.</summary>
    [JsonPropertyName("pipeline_type")]
    public required PipelineType PipelineType { get; init; }

    /// <summary>
    /// Current cron expression or <c>"one_off"</c>.
    /// </summary>
    [JsonPropertyName("schedule")]
    public required string Schedule { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public required PipelineEditScope Scope { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PipelineEditableConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Config, other.Config)
        && global::Hyperfluid.Equality.Equal(Limit, other.Limit)
        && global::Hyperfluid.Equality.Equal(LiteralCredentials, other.LiteralCredentials)
        && global::Hyperfluid.Equality.Equal(MaxDurationMinutes, other.MaxDurationMinutes)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(PipelineId, other.PipelineId)
        && global::Hyperfluid.Equality.Equal(PipelineType, other.PipelineType)
        && global::Hyperfluid.Equality.Equal(Schedule, other.Schedule)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Config));
        hash.Add(global::Hyperfluid.Equality.Hash(Limit));
        hash.Add(global::Hyperfluid.Equality.Hash(LiteralCredentials));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxDurationMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(PipelineId));
        hash.Add(global::Hyperfluid.Equality.Hash(PipelineType));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedule));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
