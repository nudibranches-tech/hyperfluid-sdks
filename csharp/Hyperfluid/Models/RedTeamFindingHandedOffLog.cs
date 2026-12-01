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
/// Audit payload for a Red Team finding handed to a coding agent in the
/// caller's workstation (ADR-0066 S10). Ids only: never the finding's text,
/// never the prompt. The actor is the enclosing request's <c>oauth_id</c>.
/// </summary>
public sealed partial record RedTeamFindingHandedOffLog
{
    /// <summary>
    /// The Code session started from the finding.
    /// </summary>
    [JsonPropertyName("code_session_id")]
    public Guid? CodeSessionId { get; init; }

    /// <summary>
    /// The record (<c>red_team_findings.id</c>).
    /// </summary>
    [JsonPropertyName("finding_id")]
    public required Guid FindingId { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>
    /// Its identity, absent on an ad hoc run's record.
    /// </summary>
    [JsonPropertyName("identity_id")]
    public Guid? IdentityId { get; init; }

    /// <summary>The <c>repository_id</c> property.</summary>
    [JsonPropertyName("repository_id")]
    public required Guid RepositoryId { get; init; }

    /// <summary>The <c>run_id</c> property.</summary>
    [JsonPropertyName("run_id")]
    public required Guid RunId { get; init; }

    /// <summary>
    /// The caller's workstation the prompt was placed in.
    /// </summary>
    [JsonPropertyName("workstation_id")]
    public Guid? WorkstationId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamFindingHandedOffLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CodeSessionId, other.CodeSessionId)
        && global::Hyperfluid.Equality.Equal(FindingId, other.FindingId)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(IdentityId, other.IdentityId)
        && global::Hyperfluid.Equality.Equal(RepositoryId, other.RepositoryId)
        && global::Hyperfluid.Equality.Equal(RunId, other.RunId)
        && global::Hyperfluid.Equality.Equal(WorkstationId, other.WorkstationId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CodeSessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(FindingId));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(IdentityId));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryId));
        hash.Add(global::Hyperfluid.Equality.Hash(RunId));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkstationId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
