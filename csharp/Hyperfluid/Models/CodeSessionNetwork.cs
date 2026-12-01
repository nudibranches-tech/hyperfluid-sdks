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
/// The sandbox's network: what its profile opens and what was refused.
/// </summary>
public sealed partial record CodeSessionNetwork
{
    /// <summary>The <c>access</c> property.</summary>
    [JsonPropertyName("access")]
    public required CodeNetworkAccessDto Access { get; init; }

    /// <summary>
    /// Internet hosts the policy allows, as the operator applied it.
    /// </summary>
    [JsonPropertyName("allowed")]
    public required IReadOnlyList<string> Allowed { get; init; }

    /// <summary>The <c>always_allowed</c> property.</summary>
    [JsonPropertyName("always_allowed")]
    public required IReadOnlyList<CodeAlwaysAllowedDto> AlwaysAllowed { get; init; }

    /// <summary>
    /// Refused destinations over the last <c>window_secs</c>, most recent first.
    /// </summary>
    [JsonPropertyName("blocked")]
    public required IReadOnlyList<CodeBlockedDestination> Blocked { get; init; }

    /// <summary>
    /// <c>false</c> when flow visibility (Cilium Hubble) is off or did not
    /// answer: <c>blocked</c> is then empty without meaning nothing was refused.
    /// </summary>
    [JsonPropertyName("blocked_available")]
    public required bool BlockedAvailable { get; init; }

    /// <summary>
    /// The curated package registries are reachable.
    /// </summary>
    [JsonPropertyName("package_managers")]
    public required bool PackageManagers { get; init; }

    /// <summary>The <c>window_secs</c> property.</summary>
    [JsonPropertyName("window_secs")]
    public required long WindowSecs { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeSessionNetwork? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Access, other.Access)
        && global::Hyperfluid.Equality.Equal(Allowed, other.Allowed)
        && global::Hyperfluid.Equality.Equal(AlwaysAllowed, other.AlwaysAllowed)
        && global::Hyperfluid.Equality.Equal(Blocked, other.Blocked)
        && global::Hyperfluid.Equality.Equal(BlockedAvailable, other.BlockedAvailable)
        && global::Hyperfluid.Equality.Equal(PackageManagers, other.PackageManagers)
        && global::Hyperfluid.Equality.Equal(WindowSecs, other.WindowSecs)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Access));
        hash.Add(global::Hyperfluid.Equality.Hash(Allowed));
        hash.Add(global::Hyperfluid.Equality.Hash(AlwaysAllowed));
        hash.Add(global::Hyperfluid.Equality.Hash(Blocked));
        hash.Add(global::Hyperfluid.Equality.Hash(BlockedAvailable));
        hash.Add(global::Hyperfluid.Equality.Hash(PackageManagers));
        hash.Add(global::Hyperfluid.Equality.Hash(WindowSecs));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
