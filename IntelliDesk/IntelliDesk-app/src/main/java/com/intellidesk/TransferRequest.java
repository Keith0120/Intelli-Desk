package com.intellidesk;
import jakarta.persistence.*;
import java.time.Instant;
/** A technician's request to hand a ticket to someone else. An admin approves (and picks the new technician) or denies it. */
@Entity @Table(name="transfer_requests", indexes=@Index(name="idx_transfer_status", columnList="status,created_at"))
public class TransferRequest {
  public enum Status { PENDING, APPROVED, DENIED, CANCELLED }
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="request_id") public Long id;
  @ManyToOne(optional=false) @JoinColumn(name="ticket_id") public Ticket ticket;
  @ManyToOne(optional=false) @JoinColumn(name="requested_by") public User requestedBy;
  /** Technician the requester would like to hand the ticket to (optional; the admin makes the final choice). */
  @ManyToOne @JoinColumn(name="preferred_technician") public User preferred;
  @Column(nullable=false,length=1000) public String reason;
  @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) public Status status;
  @Column(name="created_at",nullable=false) public Instant createdAt;
  @ManyToOne @JoinColumn(name="decided_by") public User decidedBy;
  public Instant decidedAt;
  @Column(length=1000) public String decisionNote;
  /** Technician who received the ticket when the request was approved. */
  @ManyToOne @JoinColumn(name="new_assignee") public User newAssignee;
}
