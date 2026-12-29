// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a direction is or is not open in a session (the mint answer's
/// <c>channels</c> summary): the first layer that says no.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ChannelState>))]
public readonly partial record struct ChannelState(string Value) : IStringEnum<ChannelState>
{
    /// <summary><c>allowed</c></summary>
    public static ChannelState Allowed { get; } = new("allowed");

    /// <summary><c>off_by_organization</c></summary>
    public static ChannelState OffByOrganization { get; } = new("off_by_organization");

    /// <summary><c>off_by_platform</c></summary>
    public static ChannelState OffByPlatform { get; } = new("off_by_platform");

    /// <summary><c>off_on_this_desktop</c></summary>
    public static ChannelState OffOnThisDesktop { get; } = new("off_on_this_desktop");

    /// <summary><c>not_on_this_desktop</c></summary>
    public static ChannelState NotOnThisDesktop { get; } = new("not_on_this_desktop");

    /// <summary><c>off_while_recording</c></summary>
    public static ChannelState OffWhileRecording { get; } = new("off_while_recording");

    /// <summary><c>next_session</c></summary>
    public static ChannelState NextSession { get; } = new("next_session");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "allowed"
                or "off_by_organization"
                or "off_by_platform"
                or "off_on_this_desktop"
                or "not_on_this_desktop"
                or "off_while_recording"
                or "next_session";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>allowed</c></summary>
        public const string Allowed = "allowed";

        /// <summary><c>off_by_organization</c></summary>
        public const string OffByOrganization = "off_by_organization";

        /// <summary><c>off_by_platform</c></summary>
        public const string OffByPlatform = "off_by_platform";

        /// <summary><c>off_on_this_desktop</c></summary>
        public const string OffOnThisDesktop = "off_on_this_desktop";

        /// <summary><c>not_on_this_desktop</c></summary>
        public const string NotOnThisDesktop = "not_on_this_desktop";

        /// <summary><c>off_while_recording</c></summary>
        public const string OffWhileRecording = "off_while_recording";

        /// <summary><c>next_session</c></summary>
        public const string NextSession = "next_session";
    }

    static ChannelState IStringEnum<ChannelState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ChannelState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
