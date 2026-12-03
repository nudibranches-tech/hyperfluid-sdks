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
/// The public read the landing, signup and invitation pages make on load.
/// </summary>
public sealed partial record PublicSignupPageSettings
{
    /// <summary>
    /// Strength of the glow behind the public pages, in percent: 0 draws no
    /// glow, 100 the strongest.
    /// </summary>
    [JsonPropertyName("background_intensity")]
    public required int BackgroundIntensity { get; init; }

    /// <summary>
    /// <c>#rrggbb</c> colour of the soft glow behind the public pages, or null for
    /// the theme colour.
    /// </summary>
    [JsonPropertyName("background_tint")]
    public string? BackgroundTint { get; init; }

    /// <summary>The <c>intended_use_mode</c> property.</summary>
    [JsonPropertyName("intended_use_mode")]
    public required SignupFieldMode IntendedUseMode { get; init; }

    /// <summary>
    /// The choices of "How do you plan to use the trial?", in display order.
    /// 1 to 5.
    /// </summary>
    [JsonPropertyName("intended_use_options")]
    public required IReadOnlyList<SignupIntendedUseOption> IntendedUseOptions { get; init; }

    /// <summary>
    /// External https images shown after the Hyperfluid logo, in display
    /// order. At most 4, possibly none.
    /// </summary>
    [JsonPropertyName("partner_logo_urls")]
    public required IReadOnlyList<string> PartnerLogoUrls { get; init; }

    /// <summary>The <c>requester_kind_mode</c> property.</summary>
    [JsonPropertyName("requester_kind_mode")]
    public required SignupFieldMode RequesterKindMode { get; init; }

    /// <summary>
    /// The choices of "You are signing up as", in display order. 1 to 5.
    /// </summary>
    [JsonPropertyName("requester_kind_options")]
    public required IReadOnlyList<SignupRequesterKindOption> RequesterKindOptions { get; init; }

    /// <summary>
    /// The sizes to pick from, in display order. Never empty.
    /// </summary>
    [JsonPropertyName("size_options")]
    public required IReadOnlyList<PublicSignupSizeOption> SizeOptions { get; init; }

    /// <summary>The <c>use_case_mode</c> property.</summary>
    [JsonPropertyName("use_case_mode")]
    public required SignupFieldMode UseCaseMode { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PublicSignupPageSettings? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BackgroundIntensity, other.BackgroundIntensity)
        && global::Hyperfluid.Equality.Equal(BackgroundTint, other.BackgroundTint)
        && global::Hyperfluid.Equality.Equal(IntendedUseMode, other.IntendedUseMode)
        && global::Hyperfluid.Equality.Equal(IntendedUseOptions, other.IntendedUseOptions)
        && global::Hyperfluid.Equality.Equal(PartnerLogoUrls, other.PartnerLogoUrls)
        && global::Hyperfluid.Equality.Equal(RequesterKindMode, other.RequesterKindMode)
        && global::Hyperfluid.Equality.Equal(RequesterKindOptions, other.RequesterKindOptions)
        && global::Hyperfluid.Equality.Equal(SizeOptions, other.SizeOptions)
        && global::Hyperfluid.Equality.Equal(UseCaseMode, other.UseCaseMode)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BackgroundIntensity));
        hash.Add(global::Hyperfluid.Equality.Hash(BackgroundTint));
        hash.Add(global::Hyperfluid.Equality.Hash(IntendedUseMode));
        hash.Add(global::Hyperfluid.Equality.Hash(IntendedUseOptions));
        hash.Add(global::Hyperfluid.Equality.Hash(PartnerLogoUrls));
        hash.Add(global::Hyperfluid.Equality.Hash(RequesterKindMode));
        hash.Add(global::Hyperfluid.Equality.Hash(RequesterKindOptions));
        hash.Add(global::Hyperfluid.Equality.Hash(SizeOptions));
        hash.Add(global::Hyperfluid.Equality.Hash(UseCaseMode));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
