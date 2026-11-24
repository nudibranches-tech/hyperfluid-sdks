// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where one attachment stands. Closed on the wire: the operator's status
/// carries an open state, and a state this console does not know reads as
/// <c>Waiting</c> (not settled) rather than failing the decode of the VM.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VirtualMachineDiskState>))]
public readonly partial record struct VirtualMachineDiskState(string Value) : IStringEnum<VirtualMachineDiskState>
{
    /// <summary><c>Waiting</c></summary>
    public static VirtualMachineDiskState Waiting { get; } = new("Waiting");

    /// <summary><c>Refused</c></summary>
    public static VirtualMachineDiskState Refused { get; } = new("Refused");

    /// <summary><c>Failed</c></summary>
    public static VirtualMachineDiskState Failed { get; } = new("Failed");

    /// <summary><c>PendingStart</c></summary>
    public static VirtualMachineDiskState PendingStart { get; } = new("PendingStart");

    /// <summary><c>Attaching</c></summary>
    public static VirtualMachineDiskState Attaching { get; } = new("Attaching");

    /// <summary><c>Attached</c></summary>
    public static VirtualMachineDiskState Attached { get; } = new("Attached");

    /// <summary><c>PendingRestart</c></summary>
    public static VirtualMachineDiskState PendingRestart { get; } = new("PendingRestart");

    /// <summary><c>Detaching</c></summary>
    public static VirtualMachineDiskState Detaching { get; } = new("Detaching");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "Waiting"
                or "Refused"
                or "Failed"
                or "PendingStart"
                or "Attaching"
                or "Attached"
                or "PendingRestart"
                or "Detaching";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Waiting</c></summary>
        public const string Waiting = "Waiting";

        /// <summary><c>Refused</c></summary>
        public const string Refused = "Refused";

        /// <summary><c>Failed</c></summary>
        public const string Failed = "Failed";

        /// <summary><c>PendingStart</c></summary>
        public const string PendingStart = "PendingStart";

        /// <summary><c>Attaching</c></summary>
        public const string Attaching = "Attaching";

        /// <summary><c>Attached</c></summary>
        public const string Attached = "Attached";

        /// <summary><c>PendingRestart</c></summary>
        public const string PendingRestart = "PendingRestart";

        /// <summary><c>Detaching</c></summary>
        public const string Detaching = "Detaching";
    }

    static VirtualMachineDiskState IStringEnum<VirtualMachineDiskState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VirtualMachineDiskState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
