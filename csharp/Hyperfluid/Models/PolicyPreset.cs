// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A named, one-click permission policy. <c>Default</c> mirrors the workstation's
/// provisioned policy (write-class → ask, read-class → allow); <c>AllowAll</c> is the
/// live equivalent of <c>WS_OPENCODE_AUTOAPPROVE</c> (skip every prompt); <c>ReadOnly</c>
/// denies all write-class tools while keeping reads silent. <c>Custom</c> is reported
/// (never sent) when the live per-tool policy matches none of the presets.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PolicyPreset>))]
public readonly partial record struct PolicyPreset(string Value) : IStringEnum<PolicyPreset>
{
    /// <summary><c>default</c></summary>
    public static PolicyPreset Default { get; } = new("default");

    /// <summary><c>allow_all</c></summary>
    public static PolicyPreset AllowAll { get; } = new("allow_all");

    /// <summary><c>read_only</c></summary>
    public static PolicyPreset ReadOnly { get; } = new("read_only");

    /// <summary><c>custom</c></summary>
    public static PolicyPreset Custom { get; } = new("custom");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "default" or "allow_all" or "read_only" or "custom";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>default</c></summary>
        public const string Default = "default";

        /// <summary><c>allow_all</c></summary>
        public const string AllowAll = "allow_all";

        /// <summary><c>read_only</c></summary>
        public const string ReadOnly = "read_only";

        /// <summary><c>custom</c></summary>
        public const string Custom = "custom";
    }

    static PolicyPreset IStringEnum<PolicyPreset>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PolicyPreset(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
