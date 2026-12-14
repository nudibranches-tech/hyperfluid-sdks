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
/// An apply as the Change shows it ("Applying", "Sent back").
/// </summary>
public sealed partial record ApplyView
{
    /// <summary>The <c>bounce</c> property.</summary>
    [JsonPropertyName("bounce")]
    public ApplyBounce? Bounce { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public DateTimeOffset? FinishedAt { get; init; }

    /// <summary>The <c>requested_at</c> property.</summary>
    [JsonPropertyName("requested_at")]
    public required DateTimeOffset RequestedAt { get; init; }

    /// <summary>The <c>requested_by</c> property.</summary>
    [JsonPropertyName("requested_by")]
    public required Guid RequestedBy { get; init; }

    /// <summary>
    /// Ship (any preset): the apply goes on to Staging, the sign-off and Production.
    /// </summary>
    [JsonPropertyName("ship")]
    public required bool Ship { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required ApplyState State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ApplyView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bounce, other.Bounce)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(RequestedAt, other.RequestedAt)
        && global::Hyperfluid.Equality.Equal(RequestedBy, other.RequestedBy)
        && global::Hyperfluid.Equality.Equal(Ship, other.Ship)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bounce));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Ship));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
