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
/// A credential the row is *about* but must never carry: where it lives,
/// never what it is (#3691, #4002, #4237).
/// </summary>
/// <remarks>
/// The row's <c>value</c> is empty for this kind — there is deliberately nothing
/// to show — and the console renders the sentence for [<c>CredentialLocation</c>]
/// from its own locale file. #4002 put those sentences in <c>value</c> as
/// backend-authored English, which an i18next console rendered verbatim; a
/// discriminator is what the console can actually translate, and it does not
/// grow a fourth hardcoded sentence the next time a credential takes this
/// path.
/// </remarks>
public sealed partial record PipelineFieldReferenceCredentialVariant
{
    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public string Kind { get; init; } = "credential";

    /// <summary>The <c>location</c> property.</summary>
    [JsonPropertyName("location")]
    public required CredentialLocation Location { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PipelineFieldReferenceCredentialVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Location, other.Location)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Location));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
