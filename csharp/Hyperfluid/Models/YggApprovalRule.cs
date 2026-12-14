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
/// A rule of a catalog, as stored. Named <c>YggApprovalRule</c> in the API: the access requests' own
/// <c>ApprovalRule</c> is another schema of the console.
/// </summary>
public sealed partial record YggApprovalRule
{
    /// <summary>The <c>approver</c> property.</summary>
    [JsonPropertyName("approver")]
    public required Approver Approver { get; init; }

    /// <summary>
    /// The oldest version of the rule with its current condition and approver: an approval given
    /// under any version from it on still counts (switching a rule off and on voids nothing).
    /// </summary>
    [JsonPropertyName("basis_version")]
    public required int BasisVersion { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>created_by</c> property.</summary>
    [JsonPropertyName("created_by")]
    public Guid? CreatedBy { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// One sentence the requester and the approver read ("Apps reachable from outside are checked
    /// by IT").
    /// </summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>
    /// Seeded by the platform with the catalog's defaults, not written by a person.
    /// </summary>
    [JsonPropertyName("seeded")]
    public required bool Seeded { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The <c>updated_by</c> property.</summary>
    [JsonPropertyName("updated_by")]
    public Guid? UpdatedBy { get; init; }

    /// <summary>
    /// Starts at 1, one more on every save that changes when it fires, who approves or whether it
    /// is on (a new reason moves no version): an approval records the version of the rule that
    /// asked for it.
    /// </summary>
    [JsonPropertyName("version")]
    public required int Version { get; init; }

    /// <summary>The <c>when</c> property.</summary>
    [JsonPropertyName("when")]
    public required YggRuleCondition When { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(YggApprovalRule? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Approver, other.Approver)
        && global::Hyperfluid.Equality.Equal(BasisVersion, other.BasisVersion)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(CreatedBy, other.CreatedBy)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(Seeded, other.Seeded)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(UpdatedBy, other.UpdatedBy)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(When, other.When)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Approver));
        hash.Add(global::Hyperfluid.Equality.Hash(BasisVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(Seeded));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(When));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
