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
/// <c>GET …/export/findings</c>: every stored record of the run, the three
/// verdicts included, with the identity each tracked one is linked to.
/// </summary>
public sealed partial record RedTeamFindingsExport
{
    /// <summary>The <c>findings</c> property.</summary>
    [JsonPropertyName("findings")]
    public required IReadOnlyList<RedTeamFindingResponse> Findings { get; init; }

    /// <summary>
    /// Always <c>hyperfluid.red_team.findings</c>.
    /// </summary>
    [JsonPropertyName("format")]
    public required string Format { get; init; }

    /// <summary>
    /// The method (ADR-0066 Licence): the skill, its licence and commit.
    /// </summary>
    [JsonPropertyName("method")]
    public required string Method { get; init; }

    /// <summary>The <c>run</c> property.</summary>
    [JsonPropertyName("run")]
    public required RedTeamExportedRun Run { get; init; }

    /// <summary>
    /// The version of this format: 1.
    /// </summary>
    [JsonPropertyName("version")]
    public required int Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamFindingsExport? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Findings, other.Findings)
        && global::Hyperfluid.Equality.Equal(Format, other.Format)
        && global::Hyperfluid.Equality.Equal(Method, other.Method)
        && global::Hyperfluid.Equality.Equal(Run, other.Run)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Findings));
        hash.Add(global::Hyperfluid.Equality.Hash(Format));
        hash.Add(global::Hyperfluid.Equality.Hash(Method));
        hash.Add(global::Hyperfluid.Equality.Hash(Run));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
