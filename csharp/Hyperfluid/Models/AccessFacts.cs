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
/// Who may reach what the environment runs, against what the Spec's Access items ask.
/// </summary>
public sealed partial record AccessFacts
{
    /// <summary>
    /// A sign-in stands in front of the app. The only template has none: false until it does.
    /// </summary>
    [JsonPropertyName("sign_in")]
    public required bool SignIn { get; init; }

    /// <summary>
    /// The Access items of the Spec version the pinned release is made of: none is enforced while
    /// there is no sign-in.
    /// </summary>
    [JsonPropertyName("spec_access")]
    public required int SpecAccess { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessFacts? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(SignIn, other.SignIn)
        && global::Hyperfluid.Equality.Equal(SpecAccess, other.SpecAccess)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(SignIn));
        hash.Add(global::Hyperfluid.Equality.Hash(SpecAccess));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
