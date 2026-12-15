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
/// What the Production pin of a release asks under the catalog's rules
/// (<c>GET .../releases/{id}/rules</c>), against what Production runs.
/// </summary>
public sealed partial record ReleaseRules
{
    /// <summary>
    /// The rules of <c>unmet</c> the caller may approve on the release now.
    /// </summary>
    [JsonPropertyName("can_approve")]
    public required IReadOnlyList<Guid> CanApprove { get; init; }

    /// <summary>The <c>facts</c> property.</summary>
    [JsonPropertyName("facts")]
    public required VersionFacts Facts { get; init; }

    /// <summary>
    /// Every approval the release needs, each approver resolved without the writers of what it
    /// carries.
    /// </summary>
    [JsonPropertyName("needed")]
    public required IReadOnlyList<NeededApproval> Needed { get; init; }

    /// <summary>
    /// The organization's models could not be read (see [<c>RulesEvaluation::partial</c>]).
    /// </summary>
    [JsonPropertyName("partial")]
    public required bool Partial { get; init; }

    /// <summary>
    /// The rules evaluated, at their versions.
    /// </summary>
    [JsonPropertyName("rules")]
    public required IReadOnlyList<RuleRef> Rules { get; init; }

    /// <summary>
    /// What an approval of the release binds to: send it back with one.
    /// </summary>
    [JsonPropertyName("subject_hash")]
    public required string SubjectHash { get; init; }

    /// <summary>
    /// The approvals neither its Changes nor the release itself hold: the pin is refused
    /// (<c>rules_not_approved</c>) until they are given, here or on the Changes.
    /// </summary>
    [JsonPropertyName("unmet")]
    public required IReadOnlyList<NeededApproval> Unmet { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ReleaseRules? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CanApprove, other.CanApprove)
        && global::Hyperfluid.Equality.Equal(Facts, other.Facts)
        && global::Hyperfluid.Equality.Equal(Needed, other.Needed)
        && global::Hyperfluid.Equality.Equal(Partial, other.Partial)
        && global::Hyperfluid.Equality.Equal(Rules, other.Rules)
        && global::Hyperfluid.Equality.Equal(SubjectHash, other.SubjectHash)
        && global::Hyperfluid.Equality.Equal(Unmet, other.Unmet)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CanApprove));
        hash.Add(global::Hyperfluid.Equality.Hash(Facts));
        hash.Add(global::Hyperfluid.Equality.Hash(Needed));
        hash.Add(global::Hyperfluid.Equality.Hash(Partial));
        hash.Add(global::Hyperfluid.Equality.Hash(Rules));
        hash.Add(global::Hyperfluid.Equality.Hash(SubjectHash));
        hash.Add(global::Hyperfluid.Equality.Hash(Unmet));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
