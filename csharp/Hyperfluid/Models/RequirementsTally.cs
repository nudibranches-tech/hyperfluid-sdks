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
/// The evidence a release holds for its Spec's Examples, counted from what was recorded, never
/// assumed. A count that was not recorded is absent (the console shows "—"), never 0 and never
/// "all".
/// </summary>
public sealed partial record RequirementsTally
{
    /// <summary>
    /// Examples the sign-off accepted without a check; absent before the sign-off.
    /// </summary>
    [JsonPropertyName("accepted_unchecked")]
    public int? AcceptedUnchecked { get; init; }

    /// <summary>
    /// Examples a Staging check ran against this release, and how many of them passed; absent when
    /// no run of this release was recorded.
    /// </summary>
    [JsonPropertyName("checked_on_staging")]
    public int? CheckedOnStaging { get; init; }

    /// <summary>
    /// The Examples of the Spec version the release is made of.
    /// </summary>
    [JsonPropertyName("examples")]
    public int? Examples { get; init; }

    /// <summary>The <c>passing_on_staging</c> property.</summary>
    [JsonPropertyName("passing_on_staging")]
    public int? PassingOnStaging { get; init; }

    /// <summary>
    /// Examples with a passing test in the release's Build (W1-C binds tests to Examples; absent
    /// until then).
    /// </summary>
    [JsonPropertyName("passing_tests")]
    public int? PassingTests { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RequirementsTally? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AcceptedUnchecked, other.AcceptedUnchecked)
        && global::Hyperfluid.Equality.Equal(CheckedOnStaging, other.CheckedOnStaging)
        && global::Hyperfluid.Equality.Equal(Examples, other.Examples)
        && global::Hyperfluid.Equality.Equal(PassingOnStaging, other.PassingOnStaging)
        && global::Hyperfluid.Equality.Equal(PassingTests, other.PassingTests)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AcceptedUnchecked));
        hash.Add(global::Hyperfluid.Equality.Hash(CheckedOnStaging));
        hash.Add(global::Hyperfluid.Equality.Hash(Examples));
        hash.Add(global::Hyperfluid.Equality.Hash(PassingOnStaging));
        hash.Add(global::Hyperfluid.Equality.Hash(PassingTests));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
