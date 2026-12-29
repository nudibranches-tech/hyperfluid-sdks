// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ContainerAppArgocdResponse</c> object.</summary>
public sealed partial record ContainerAppArgocdResponse
{
    /// <summary>The <c>application</c> property.</summary>
    [JsonPropertyName("application")]
    public ArgocdApplicationDetail? Application { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required ContainerAppArgocdState State { get; init; }

    /// <summary>
    /// Name of the Argo CD application that tracks this app. Absent when none does.
    /// </summary>
    [JsonPropertyName("tracked_instance")]
    public string? TrackedInstance { get; init; }

    /// <summary>The <c>unresolved_reason</c> property.</summary>
    [JsonPropertyName("unresolved_reason")]
    public ArgocdUnresolvedReason? UnresolvedReason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerAppArgocdResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Application, other.Application)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(TrackedInstance, other.TrackedInstance)
        && global::Hyperfluid.Equality.Equal(UnresolvedReason, other.UnresolvedReason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Application));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(TrackedInstance));
        hash.Add(global::Hyperfluid.Equality.Hash(UnresolvedReason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
