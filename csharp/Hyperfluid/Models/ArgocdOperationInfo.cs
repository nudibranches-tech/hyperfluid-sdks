// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ArgocdOperationInfo</c> object.</summary>
public sealed partial record ArgocdOperationInfo
{
    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public DateTimeOffset? FinishedAt { get; init; }

    /// <summary>
    /// Argo CD's text, sanitized.
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required ArgocdOperationPhase Phase { get; init; }

    /// <summary>The <c>resources_done</c> property.</summary>
    [JsonPropertyName("resources_done")]
    public int? ResourcesDone { get; init; }

    /// <summary>The <c>resources_total</c> property.</summary>
    [JsonPropertyName("resources_total")]
    public int? ResourcesTotal { get; init; }

    /// <summary>The <c>revision</c> property.</summary>
    [JsonPropertyName("revision")]
    public string? Revision { get; init; }

    /// <summary>The <c>started_at</c> property.</summary>
    [JsonPropertyName("started_at")]
    public DateTimeOffset? StartedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArgocdOperationInfo? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(ResourcesDone, other.ResourcesDone)
        && global::Hyperfluid.Equality.Equal(ResourcesTotal, other.ResourcesTotal)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourcesDone));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourcesTotal));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
