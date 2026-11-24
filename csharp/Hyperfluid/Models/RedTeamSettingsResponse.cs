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
/// What decides the model of an environment's audits.
/// </summary>
public sealed partial record RedTeamSettingsResponse
{
    /// <summary>
    /// The model this environment's audits use when a run names none.
    /// Absent: the platform default applies.
    /// </summary>
    [JsonPropertyName("default_model")]
    public string? DefaultModel { get; init; }

    /// <summary>
    /// The models the organization's <c>red_team_allowed_models</c> rule lets an
    /// audit reach outside the cluster. Any other model is only reached
    /// while it is served in the cluster.
    /// </summary>
    [JsonPropertyName("external_models")]
    public required IReadOnlyList<string> ExternalModels { get; init; }

    /// <summary>
    /// The platform's default model. Absent: the platform sets none, so an
    /// audit needs a model from the environment or from the run itself.
    /// </summary>
    [JsonPropertyName("platform_default_model")]
    public string? PlatformDefaultModel { get; init; }

    /// <summary>
    /// When the environment's model was last set or cleared.
    /// </summary>
    [JsonPropertyName("updated_at")]
    public DateTimeOffset? UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamSettingsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DefaultModel, other.DefaultModel)
        && global::Hyperfluid.Equality.Equal(ExternalModels, other.ExternalModels)
        && global::Hyperfluid.Equality.Equal(PlatformDefaultModel, other.PlatformDefaultModel)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultModel));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalModels));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformDefaultModel));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
