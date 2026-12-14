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
/// What the live app says about the pinned release.
/// </summary>
public sealed partial record Observation
{
    /// <summary>The <c>app</c> property.</summary>
    [JsonPropertyName("app")]
    public RunningApp? App { get; init; }

    /// <summary>
    /// What the app carries beyond the release (an init container, a secret
    /// mount, another env var or port).
    /// </summary>
    [JsonPropertyName("foreign")]
    public required IReadOnlyList<string> Foreign { get; init; }

    /// <summary>The <c>observed_hash</c> property.</summary>
    [JsonPropertyName("observed_hash")]
    public string? ObservedHash { get; init; }

    /// <summary>
    /// The app reports Ready with an updated replica ready.
    /// </summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required ObservationState State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Observation? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(App, other.App)
        && global::Hyperfluid.Equality.Equal(Foreign, other.Foreign)
        && global::Hyperfluid.Equality.Equal(ObservedHash, other.ObservedHash)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(App));
        hash.Add(global::Hyperfluid.Equality.Hash(Foreign));
        hash.Add(global::Hyperfluid.Equality.Hash(ObservedHash));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
