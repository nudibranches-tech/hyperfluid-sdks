// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ScmPodCheck</c> object.</summary>
public sealed partial record ScmPodCheck
{
    /// <summary>
    /// The image has the <c>gh</c>/<c>glab</c> shim that re-reads the token file.
    /// </summary>
    [JsonPropertyName("image_has_token_shim")]
    public required bool ImageHasTokenShim { get; init; }

    /// <summary>The <c>repositories</c> property.</summary>
    [JsonPropertyName("repositories")]
    public required IReadOnlyList<ScmPodRepoCheck> Repositories { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required ScmPodState State { get; init; }

    /// <summary>
    /// Whether the token in the pod is the stored one. <c>None</c> for a minted
    /// token, or when the pod could not say.
    /// </summary>
    [JsonPropertyName("token_current")]
    public bool? TokenCurrent { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ScmPodCheck? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ImageHasTokenShim, other.ImageHasTokenShim)
        && global::Hyperfluid.Equality.Equal(Repositories, other.Repositories)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(TokenCurrent, other.TokenCurrent)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ImageHasTokenShim));
        hash.Add(global::Hyperfluid.Equality.Hash(Repositories));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenCurrent));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
